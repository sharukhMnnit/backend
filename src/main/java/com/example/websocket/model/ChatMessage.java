package com.example.websocket.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;

@Document(collection = "messages")
@CompoundIndexes({
    @CompoundIndex(name = "chat_history_idx", def = "{'sender': 1, 'receiver': 1, 'timestamp': -1}")
})
public class ChatMessage {

    @Id
    private String id;

    private MessageType type;
    private String content;
    private String sender;
    private String receiver;
    private String timestamp;
    private MessageStatus status;
    private String frontId;

    // --- Enums ---
    public enum MessageType {
        CHAT,
        JOIN,
        LEAVE,
        TYPING
    }

    public enum MessageStatus {
        RECEIVED, DELIVERED, READ, SENT
    }

    // --- Constructors ---
    public ChatMessage() {
    }

    public ChatMessage(String content, String sender, MessageType type) {
        this.content = content;
        this.sender = sender;
        this.type = type;
    }

    // --- Getters and Setters ---

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public MessageType getType() {
        return type;
    }

    // FIX: This is the correct way to set an Enum. 
    // You don't need valueOf() or toUpperCase() because 'type' is already the Enum.
    public void setType(MessageType type) {
        this.type = type;
    }

    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

    public String getSender() {
        return sender;
    }
    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getReceiver() {
        return receiver;
    }
    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public MessageStatus getStatus() {
        return status;
    }
    public void setStatus(MessageStatus status) {
        this.status = status;
    }

    public String getFrontId() {
        return frontId;
    }
    public void setFrontId(String frontId) {
        this.frontId = frontId;
    }
}