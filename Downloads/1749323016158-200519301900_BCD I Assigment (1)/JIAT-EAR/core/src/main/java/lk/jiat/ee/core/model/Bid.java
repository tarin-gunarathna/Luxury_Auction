package lk.jiat.ee.core.model;

import java.io.Serializable;
import java.util.Date;

public class Bid implements Serializable {
    Integer id;
    User user;
    Integer productId;
    Double bid;
    Date bidPlacedTime;

    public Bid() {
    }

    public Bid(Integer id, User user, Integer productId, Double bid, Date bidPlacedTime) {
        this.id = id;
        this.user = user;
        this.productId = productId;
        this.bid = bid;
        this.bidPlacedTime = bidPlacedTime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Double getBid() {
        return bid;
    }

    public void setBid(Double bid) {
        this.bid = bid;
    }

    public Date getBidPlacedTime() {
        return bidPlacedTime;
    }

    public void setBidPlacedTime(Date bidPlacedTime) {
        this.bidPlacedTime = bidPlacedTime;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }
}
