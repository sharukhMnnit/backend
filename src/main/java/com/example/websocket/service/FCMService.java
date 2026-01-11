package com.example.websocket.service;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import org.springframework.stereotype.Service;

@Service
public class FCMService {

    public void sendNotification(String targetToken, String title, String body) {
        if (targetToken == null || targetToken.isEmpty()) return;

        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        Message message = Message.builder()
                .setToken(targetToken)
                .setNotification(notification)
                .putData("click_action", "FLUTTER_NOTIFICATION_CLICK") // or your android intent
                .build();

        try {
            FirebaseMessaging.getInstance().send(message);
            System.out.println("FCM Notification sent successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}