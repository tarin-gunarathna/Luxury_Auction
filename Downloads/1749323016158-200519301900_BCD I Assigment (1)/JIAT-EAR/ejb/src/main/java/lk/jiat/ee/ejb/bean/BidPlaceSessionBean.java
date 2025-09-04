package lk.jiat.ee.ejb.bean;

import jakarta.ejb.Stateless;
import lk.jiat.ee.core.model.Bid;
import lk.jiat.ee.ejb.remote.BidPlaceService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Stateless
public class BidPlaceSessionBean implements BidPlaceService {

    private static final List<Bid> bidList = new ArrayList<>();

    @Override
    public Bid getBidById(int id) {
        return bidList.stream()
                .filter(bid -> bid.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Bid> getAllBidPlaces() {
        return bidList;
    }

    @Override
    public void placeBid(Bid bid) {
        bidList.add(bid);
    }

    @Override
    public Bid getHighestBidForProduct(int productId) {
        return bidList.stream()
                .filter(bid -> bid.getProductId() == productId)
                .max(Comparator.comparingDouble(Bid::getBid))
                .orElse(null);
    }


    @Override
    public boolean isUserHighestBidder(int userId, int productId) {
        Bid highestBid = getHighestBidForProduct(productId);
        return highestBid != null && highestBid.getUser().getUserId() == userId;
    }


    @Override
    public List<Bid> getBidsForProduct(int productId) {
        List<Bid> productBidsList = new ArrayList<>();

        productBidsList.add(
                bidList.stream()
                        .filter(bid -> bid.getProductId() == productId)
                        .findFirst()
                        .orElse(null)
        );
        return productBidsList;
    }
}
