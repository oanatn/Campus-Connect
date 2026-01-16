package com.oana.campusconnect.models;

import java.time.LocalDateTime;

public class Comment {
    public Comment (long id, long userid, long postid, String content, LocalDateTime created, LocalDateTime updated) {
        this.ID=id;
        this.authorID=userid;
        this.postID=postid;
        this.content=content;
        this.createdAt=created;
        this.updatedAt=updated;
    }

    private long ID;
    private long authorID;
    private long postID;
    private String content;
private LocalDateTime createdAt;
private LocalDateTime updatedAt;

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public long getAuthorID() {
        return authorID;
    }

    public void setAuthorID(long authorID) {
        this.authorID = authorID;
    }

    public long getPostID() {
        return postID;
    }

    public void setPostID(long postID) {
        this.postID = postID;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}

