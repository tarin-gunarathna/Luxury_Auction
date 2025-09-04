package lk.jiat.ee.ejb.listner;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.MessageDriven;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.jms.TextMessage;
import lk.jiat.ee.core.boardcaster.BidSocketBroadcaster;
import lk.jiat.ee.core.model.Bid;

@MessageDriven(
        activationConfig = {
                @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "jms/MyTopic"),
                @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Topic")
        }
)
public class BidBroadcastListener implements MessageListener {

    @Override
    public void onMessage(Message message) {
        System.out.println("onMessage");
        try {
            if (message instanceof TextMessage textMessage) {

                Gson gson = new Gson();
                JsonObject json = JsonParser.parseString(textMessage.getText()).getAsJsonObject();
                JsonElement bidElement = json.get("bidData");

                Bid bid = gson.fromJson(bidElement, Bid.class);
                double currentMaxBid = json.get("currentMaxBid").getAsDouble();
                System.out.println("BroadcastListner currentMaxBid: " + currentMaxBid);

                BidSocketBroadcaster.broadcast(bid, currentMaxBid);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
