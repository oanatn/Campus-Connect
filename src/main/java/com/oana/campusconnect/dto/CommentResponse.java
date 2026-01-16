package com.oana.campusconnect.dto;

import com.oana.campusconnect.models.Comment;

import java.time.LocalDateTime;

public class CommentResponse {
    public long id;
    public long authorId;
    public long postId;
    public String content;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;

    public CommentResponse(Comment c) {
        this.id=c.getID();
        this.authorId=c.getAuthorID();
        this.postId=c.getPostID();
        this.content=c.getContent();
        this.createdAt=c.getCreatedAt();
        this.updatedAt=c.getUpdatedAt();
    }
}

