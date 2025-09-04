package lk.jiat.ee.core.model;

import java.io.Serializable;
import java.util.Date;

public class Auction implements Serializable {

    Integer id;
    String title;
    String model;
    String imageURL;
    Double startingBid;
    Date startingDate;
    Date endingDate;
    String description;

    public Auction() {
    }

    public Auction(Integer id, String title, String model, String imageURL, Double startingBid, Date startingDate, Date endingDate, String description) {
        this.id = id;
        this.title = title;
        this.model = model;
        this.imageURL = imageURL;
        this.startingBid = startingBid;
        this.startingDate = startingDate;
        this.endingDate = endingDate;
        this.description = description;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    public Double getStartingBid() {
        return startingBid;
    }

    public void setStartingBid(Double startingBid) {
        this.startingBid = startingBid;
    }

    public Date getStartingDate() {
        return startingDate;
    }

    public void setStartingDate(Date startingDate) {
        this.startingDate = startingDate;
    }

    public Date getEndingDate() {
        return endingDate;
    }

    public void setEndingDate(Date endingDate) {
        this.endingDate = endingDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
