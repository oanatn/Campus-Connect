package com.oana.campusconnect.dto;

import com.oana.campusconnect.models.Message;

import java.time.LocalDateTime;

public class MessageResponse {
    public long senderId;
    public long receiverId;
    public String content;
    public LocalDateTime sentAt;

    public MessageResponse(Message m) {
        this.senderId=m.getSenderID();
        this.receiverId=m.getReceiverID();
        this.content=m.getContent();
        this.sentAt=m.getSentAt();
    }
}

