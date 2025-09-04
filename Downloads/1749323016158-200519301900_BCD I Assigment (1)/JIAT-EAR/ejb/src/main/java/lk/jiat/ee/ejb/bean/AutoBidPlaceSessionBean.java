package lk.jiat.ee.ejb.bean;

import jakarta.ejb.Stateless;
import lk.jiat.ee.core.model.AutoBid;
import lk.jiat.ee.core.model.Bid;
import lk.jiat.ee.ejb.remote.AutoBidPlaceService;

import java.util.ArrayList;
import java.util.List;

@Stateless
public class AutoBidPlaceSessionBean implements AutoBidPlaceService {

    private static final List<AutoBid> autoBidList = new ArrayList<>();

    @Override
    public AutoBid getAutoBidById(int id) {
        return autoBidList.stream()
                .filter(bid -> bid.getAutoBidId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<AutoBid> getAllAutoBid() {
        return autoBidList;
    }

    @Override
    public void placeAutoBid(AutoBid autoBid) {
        autoBidList.add(autoBid);
    }

    @Override
    public List<AutoBid> getAutoBidsForProduct(int productId) {
        List<AutoBid> productAutoBidsList = new ArrayList<>();

        productAutoBidsList.add(
                autoBidList.stream()
                        .filter(bid -> bid.getProductId() == productId)
                        .findFirst()
                        .orElse(null)
        );
        return productAutoBidsList;

    }

}
