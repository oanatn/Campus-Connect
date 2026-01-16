package com.oana.campusconnect.models;

import java.time.LocalDateTime;

public class Report {
    private long ID;
    private long senderID;
    private String targetType;
    private long targetID;
    private String reason;
    private String status;
    private LocalDateTime createdAt;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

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

    public String getTargetType() {
        return targetType;
    }

    public void setTargetType(String targetType) {
        this.targetType = targetType;
    }

    public long getTargetID() {
        return targetID;
    }

    public void setTargetID(long targetID) {
        this.targetID = targetID;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Report(long id, long senderId, String type, long targetId, String reason, String status, LocalDateTime created) {
        this.ID=id;
        this.senderID=senderId;
        this.targetType=type;
        this.targetID=targetId;
        this.reason=reason;
        this.status=status;
        this.createdAt=created;
    }
}

