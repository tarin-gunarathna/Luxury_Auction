package lk.jiat.ee.ejb.remote;

import jakarta.ejb.Remote;
import lk.jiat.ee.core.model.AutoBid;
import lk.jiat.ee.core.model.Bid;

import java.util.List;

@Remote
public interface AutoBidPlaceService {
    AutoBid getAutoBidById(int id);
    List<AutoBid> getAllAutoBid();
    void placeAutoBid(AutoBid autoBid);
    List <AutoBid> getAutoBidsForProduct(int productId);
}
