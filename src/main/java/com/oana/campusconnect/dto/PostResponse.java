package com.oana.campusconnect.dto;

import com.oana.campusconnect.models.Post;

import java.time.LocalDateTime;

public class PostResponse {
    public long id;
    public long authorId;
    public String title;
    public String content;
    public String subject;
    public String category;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;

    public PostResponse(Post p) {
        this.id=p.getID();
        this.authorId=p.getAuthorID();
        this.title=p.getTitle();
        this.content=p.getContent();
        this.subject=p.getSubject();
        this.category=p.getCategory();
        this.createdAt=p.getCreatedAt();
        this.updatedAt=p.getUpdatedAt();
    }
}

