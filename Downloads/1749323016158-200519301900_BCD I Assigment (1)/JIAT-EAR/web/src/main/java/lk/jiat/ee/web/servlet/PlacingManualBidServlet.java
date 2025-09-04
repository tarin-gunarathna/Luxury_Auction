package lk.jiat.ee.web.servlet;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.annotation.Resource;
import jakarta.ejb.EJB;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSContext;
import jakarta.jms.Topic;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.jiat.ee.core.dto.ResponseDTO;
import lk.jiat.ee.core.model.Auction;
import lk.jiat.ee.core.model.Bid;
import lk.jiat.ee.ejb.remote.AuctionService;
import lk.jiat.ee.ejb.remote.BidPlaceService;
import lk.jiat.ee.ejb.remote.UserService;
import lk.jiat.ee.web.bot.AutoBidManager;

import java.io.IOException;
import java.util.Comparator;
import java.util.Date;

@WebServlet("/PlacingManualBidServlet")
public class PlacingManualBidServlet extends HttpServlet {

    @EJB
    private BidPlaceService bidPlaceService;

    @EJB
    private UserService userService;

    @EJB
    private AutoBidManager autoBidManager;

    @EJB
    private AuctionService auctionService;

    @Resource(lookup = "jms/MyConnectionFactory")
    private ConnectionFactory connectionFactory;

    @Resource(lookup = "jms/MyTopic")
    private Topic bidTopic;


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("PlacingManualBid doPost");

        Gson gson = new Gson();
        JsonObject json = gson.fromJson(request.getReader(), JsonObject.class);
        ResponseDTO responseDTO = new ResponseDTO();

        double bidAmount = json.get("bid").getAsDouble();
        int productId = json.get("productId").getAsInt();
        Integer userId = Integer.parseInt(request.getSession().getAttribute("userId").toString());

        Auction product = auctionService.getActionById(productId);
        if(product == null){
            responseDTO.setSuccess(false);
            responseDTO.setContent("Action Product not found");
        } else if (product.getStartingDate().after(new Date()) && product.getEndingDate().before(new Date())) {
            double productCurrentMaxBid = bidPlaceService.getAllBidPlaces().stream()
                    .filter(bid -> bid.getProductId() == productId)
                    .mapToDouble(Bid::getBid)
                    .max()
                    .orElse(0.0);

            if(productCurrentMaxBid > bidAmount){
                responseDTO.setSuccess(false);
                responseDTO.setContent("Product bid too low");
            } else {
                Bid bidObject = new Bid();
                bidObject.setUser(userService.getUserById(userId));
                bidObject.setBid(bidAmount);
                int bidId = bidPlaceService.getAllBidPlaces().stream()
                        .max(Comparator.comparing(Bid::getId))
                        .map(bid -> bid.getId() + 1)
                        .orElse(1);
                bidObject.setProductId(productId);
                bidObject.setId(bidId);
                bidObject.setBidPlacedTime(new Date());
                bidPlaceService.placeBid(bidObject);


                double currentMaxBid = bidPlaceService.getAllBidPlaces().stream()
                        .filter(bid -> bid.getProductId() == bidObject.getProductId())
                        .mapToDouble(Bid::getBid)
                        .max()
                        .orElse(0.0);

                JsonObject message = new JsonObject();
                message.add("bidData", gson.toJsonTree(bidObject));
                message.addProperty("currentMaxBid", currentMaxBid);

                try (JMSContext context = connectionFactory.createContext()) {
                    context.createProducer().send(bidTopic, message.toString());
                }

                autoBidManager.triggerAutoBidding(productId);
            }
        }



        responseDTO.setSuccess(true);
        response.setContentType("application/json");
        response.getWriter().print(gson.toJson(responseDTO));
    }
}
