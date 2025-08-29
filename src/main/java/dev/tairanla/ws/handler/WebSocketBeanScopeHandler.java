package dev.tairanla.ws.handler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import dev.tairanla.beans.MyWebSocketBean;

@Component
public class WebSocketBeanScopeHandler extends TextWebSocketHandler {

    @Autowired
    private MyWebSocketBean myWebSocketBean;

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        System.out.println("New WebSocket connection established. MyWebSocketBean ID: " + myWebSocketBean.getId() + "\n"
                + "Session ID: " + session.getId());
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message)
            throws Exception {
        String payload = message.getPayload();
        System.out.println("Received message: " + payload + " from Session ID: " + session.getId());
        session.sendMessage(new TextMessage(
                "Echo from server (MyWebSocketBean ID: " + myWebSocketBean.getId() + "): " + payload));
    }
}
