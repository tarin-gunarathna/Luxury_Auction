package lk.jiat.ee.core.boardcaster;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.websocket.Session;
import lk.jiat.ee.core.model.Bid;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BidSocketBroadcaster {

    private static final Map<Integer, Map<Session, String>> productSessions = new ConcurrentHashMap<>();
    private static final Gson gson = new Gson();

    public static void registerSession(int productId, Session session) {
        productSessions.computeIfAbsent(productId, k -> new ConcurrentHashMap<>())
                .put(session, "");
    }

    public static void removeSession(int productId, Session session) {
        Map<Session, String> sessions = productSessions.get(productId);
        if (sessions != null) {
            sessions.remove(session);
        }
    }

    public static void broadcast(Bid bid, double currentMaxBid) {
        int productId = bid.getProductId();
        Map<Session, String> sessions = productSessions.get(productId);
        if (sessions != null) {
            JsonObject message = new JsonObject();
            message.add("bid", gson.toJsonTree(bid));
            message.addProperty("currentMaxBid", currentMaxBid);

            String messageStr = gson.toJson(message);

            for (Session session : sessions.keySet()) {
                try {
                    session.getBasicRemote().sendText(messageStr);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}