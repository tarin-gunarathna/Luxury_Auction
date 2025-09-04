package lk.jiat.ee.web.bot;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.ejb.EJB;
import jakarta.ejb.Startup;
import jakarta.ejb.Stateless;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSContext;
import jakarta.jms.Topic;
import lk.jiat.ee.core.model.Auction;
import lk.jiat.ee.core.model.AutoBid;
import lk.jiat.ee.core.model.Bid;
import lk.jiat.ee.ejb.remote.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

@Stateless
@Startup
public class AutoBidManager {
    private static final double MIN_BID_INCREMENT = 1.0;

    @EJB
    private BidPlaceService bidPlaceService;

    @EJB
    private AutoBidPlaceService autoBidPlaceService;

    @EJB
    private UserService userService;

    @EJB
    private AuctionService productService;

    @Resource(lookup = "jms/MyConnectionFactory")
    private ConnectionFactory connectionFactory;

    @Resource(lookup = "jms/MyTopic")
    private Topic bidTopic;

    private final ExecutorService bidProcessingPool = Executors.newFixedThreadPool(10);
    private final Map<Integer, ReentrantLock> productLocks = new ConcurrentHashMap<>();
    private final Map<Integer, Instant> lastBidTimeMap = new ConcurrentHashMap<>();
    private int productId;


    public void triggerAutoBidding(int productId) {
        if (isValidAuction(productId)) {
            List<AutoBid> productAutoBids = autoBidPlaceService.getAllAutoBid().stream()
                    .filter(ab -> ab.getProductId() == productId)
                    .collect(Collectors.toList());

            this.productId = productId;
            bidProcessingPool.submit(() -> processProductBids(productId, productAutoBids));
        }
    }

    private void processProductBids(int productId, List<AutoBid> autoBids) {
        ReentrantLock lock = productLocks.computeIfAbsent(productId, k -> new ReentrantLock());
        if (!lock.tryLock()) return;

        try {
            AtomicReference<Double> currentMaxRef = new AtomicReference<>(0.0);

            try {
                double max = bidPlaceService.getAllBidPlaces()
                        .stream()
                        .filter(bid -> bid.getProductId() == productId)
                        .mapToDouble(Bid::getBid)
                        .max()
                        .orElseGet(() -> productService.getActionById(productId).getStartingBid());
                currentMaxRef.set(max);
            } catch (Exception e) {
                System.err.println("Error calculating current max bid: " + e.getMessage());
                currentMaxRef.set(productService.getActionById(productId).getStartingBid());
            }

            List<AutoBid> filteredBids = autoBids.stream()
                    .filter(ab -> ab.getAutoBidAmount() > currentMaxRef.get())
                    .sorted(Comparator.comparingDouble(AutoBid::getAutoBidAmount))
                    .collect(Collectors.toList());


            double bidValue = currentMaxRef.get();

            for (AutoBid autoBid : filteredBids) {
                bidValue = calculateNextBid(bidValue, autoBid.getAutoBidAmount());

                if (bidValue <= autoBid.getAutoBidAmount()) {
                    if (!isUserHighestBidder(autoBid, productId)) {
                        createBid(autoBid, productId, bidValue);

                    }
                }
            }
        } finally {
            lock.unlock();
        }
    }

    private boolean isValidAuction(int productId) {
        Auction auction = productService.getActionById(productId);

        if (auction == null) {
            return false;
        } else if (!(auction.getStartingDate().after(new Date()) && auction.getEndingDate().before(new Date()))){
            return true;
        }

        return false;
    }

    private boolean isUserHighestBidder(AutoBid autoBid, int productId) {
        return bidPlaceService.getAllBidPlaces().stream()
                .filter(b -> b.getProductId() == productId)
                .max(Comparator.comparingDouble(Bid::getBid))
                .map(b -> b.getUser().getUserId() == autoBid.getUser().getUserId())
                .orElse(false);
    }

    private double calculateNextBid(double current, double maxLimit) {
        double increment = Math.max(MIN_BID_INCREMENT, current * 0.01);
        double nextBid = current + increment;
        return BigDecimal.valueOf(Math.min(nextBid, maxLimit))
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    private void createBid(AutoBid autoBid, int productId, double amount) {
        System.out.println("Creating bid for " + autoBid.getProductId() + " with amount " + amount);

        Bid bid = new Bid();
        bid.setBid(amount);
        bid.setProductId(productId);
        bid.setUser(autoBid.getUser());
        bid.setBidPlacedTime(new Date());

        int bidId = bidPlaceService.getAllBidPlaces().stream()
                .map(Bid::getId)
                .max(Integer::compareTo)
                .orElse(0) + 1;
        bid.setId(bidId);

        bid.setId(bidId);

        bidPlaceService.placeBid(bid);
        lastBidTimeMap.put(productId, Instant.now());

        System.out.println("Bid placed successfully");
        System.out.println("Auto Bid Placed id : " + bid.getId());
        System.out.println("Auto Bid Placed product : " + productId);

        double currentMaxBid = bidPlaceService.getAllBidPlaces().stream()
                .filter(bidL -> bidL.getProductId() == bid.getProductId())
                .mapToDouble(Bid::getBid)
                .max()
                .orElse(0.0);

        Gson gson = new Gson();
        JsonObject message = new JsonObject();
        message.add("bidData", gson.toJsonTree(bid));
        message.addProperty("currentMaxBid", currentMaxBid);

        System.out.println("Brodcast send message"+message);

        try (JMSContext context = connectionFactory.createContext()) {
            System.out.println("Call broadcaster");
            context.createProducer().send(bidTopic, message.toString());
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    @PostConstruct
    public void startAutoBidWatcher() {
        Executors.newSingleThreadScheduledExecutor().scheduleAtFixedRate(() -> {
            try {
                List<Auction> activeProducts = productService.getAllActions().stream()
                        .filter(p -> Instant.now().isAfter(p.getStartingDate().toInstant()))
                        .filter(p -> Instant.now().isBefore(p.getEndingDate().toInstant()))
                        .collect(Collectors.toList());

                Instant now = Instant.now();
                for (Auction product : activeProducts) {
                    int productId = product.getId();
                    Instant lastBidTime = lastBidTimeMap.getOrDefault(productId, Instant.MIN);

                    if (lastBidTime.plusSeconds(10).isBefore(now)) {
                        System.out.println("No bid in last 10s for product " + productId + ". Triggering autobid.");
                        triggerAutoBidding(productId);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, 0, 10, java.util.concurrent.TimeUnit.SECONDS);
    }

}