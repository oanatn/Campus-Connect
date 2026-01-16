package com.oana.campusconnect.models;

import java.time.LocalDateTime;

public class Message {
    public Message(long id, long sender, long receiver, String content, LocalDateTime sent) {
        this.ID=id;
        this.senderID=sender;
        this.receiverID=receiver;
        this.content=content;
        this.sentAt=sent;
    }

private long ID;
private long senderID;
private long receiverID;
private String content;
private LocalDateTime sentAt;

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public long getSenderID() {
        return senderID;
    }

    public void setSenderID(long senderID) {
        this.senderID = senderID;
    }

    public long getReceiverID() {
        return receiverID;
    }

    public void setReceiverID(long receiverID) {
        this.receiverID = receiverID;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }
}

