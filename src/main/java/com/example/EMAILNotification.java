package com.example;

public class EMAILNotification implements NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("Sending Email notification: " + message);
    }
}
