package com.example.websocket.controller;

import com.example.websocket.model.ChatMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;
import java.security.Principal;

@Component
public class WebSocketEventListener {

    @Autowired
    private SimpMessageSendingOperations messagingTemplate;

    @EventListener
    public void handleWebSocketConnectListener(SessionConnectedEvent event) {
        Principal user = event.getUser();
        if (user != null) {
            System.out.println("User Connected: " + user.getName());
            // Broadcast "ONLINE" status to public topic
            ChatMessage statusMsg = new ChatMessage();
            statusMsg.setSender(user.getName());
            statusMsg.setType(ChatMessage.MessageType.JOIN); 
            messagingTemplate.convertAndSend("/topic/public", statusMsg);
        }
    }

    @EventListener
    public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
        StompHeaderAccessor headerAccessor = StompHeaderAccessor.wrap(event.getMessage());
        Principal user = headerAccessor.getUser();
        
        if (user != null) {
            System.out.println("User Disconnected: " + user.getName());
            ChatMessage statusMsg = new ChatMessage();
            statusMsg.setSender(user.getName());
            statusMsg.setType(ChatMessage.MessageType.LEAVE);
            messagingTemplate.convertAndSend("/topic/public", statusMsg);
        }
    }
}