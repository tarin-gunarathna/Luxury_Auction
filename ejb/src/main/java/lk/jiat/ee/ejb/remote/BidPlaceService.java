package lk.jiat.ee.ejb.remote;

import jakarta.ejb.Remote;
import lk.jiat.ee.core.model.Bid;
import lk.jiat.ee.core.model.User;

import java.util.List;

@Remote
public interface BidPlaceService {
    Bid getBidById(int id);
    List<Bid> getAllBidPlaces();
    void placeBid(Bid bid);
    Bid getHighestBidForProduct (int productId);
    boolean isUserHighestBidder(int userId, int productId);
    List<Bid> getBidsForProduct(int productId);
}
