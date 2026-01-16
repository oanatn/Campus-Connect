package com.oana.campusconnect.dto;

import java.time.LocalDateTime;

public class ChatMessageResponse {
    public long id;
    public long senderId;
    public long receiverId;
    public String content;
    public LocalDateTime sentAt;
}
