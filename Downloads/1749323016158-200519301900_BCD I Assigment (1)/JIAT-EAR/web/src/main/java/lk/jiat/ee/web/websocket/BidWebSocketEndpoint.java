package lk.jiat.ee.web.websocket;

import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import lk.jiat.ee.core.boardcaster.BidSocketBroadcaster;

@ServerEndpoint("/bidUpdates/{productId}")
public class BidWebSocketEndpoint {

    @OnOpen
    public void onOpen(Session session, @PathParam("productId") int productId) {
        BidSocketBroadcaster.registerSession(productId, session);
    }

    @OnClose
    public void onClose(Session session, @PathParam("productId") int productId) {
        BidSocketBroadcaster.removeSession(productId, session);
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        throwable.printStackTrace(); // Use logger in prod
    }

}