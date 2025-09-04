package lk.jiat.ee.core.model;

import java.io.Serializable;

public class AutoBid implements Serializable {
    Integer autoBidId;
    Integer productId;
    User user;
    Double autoBidAmount;

    public AutoBid() {

    }

    public AutoBid(Integer autoBidId, Integer productId, User user, Double autoBidAmount) {
        this.autoBidId = autoBidId;
        this.productId = productId;
        this.user = user;
        this.autoBidAmount = autoBidAmount;
    }

    public Integer getAutoBidId() {
        return autoBidId;
    }

    public void setAutoBidId(Integer autoBidId) {
        this.autoBidId = autoBidId;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Double getAutoBidAmount() {
        return autoBidAmount;
    }

    public void setAutoBidAmount(Double autoBidAmount) {
        this.autoBidAmount = autoBidAmount;
    }
}
