package com.sryel.bharatcore.model;

import java.sql.Timestamp;

public class Mail {
    private final int id;
    private final String senderName;
    private final String message;
    private final Timestamp sentAt;

    public Mail(int id, String senderName, String message, Timestamp sentAt) {
        this.id = id;
        this.senderName = senderName;
        this.message = message;
        this.sentAt = sentAt;
    }

    public int getId() { return id; }
    public String getSenderName() { return senderName; }
    public String getMessage() { return message; }
    public Timestamp getSentAt() { return sentAt; }
}
