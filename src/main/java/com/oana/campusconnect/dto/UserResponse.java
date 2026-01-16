package com.oana.campusconnect.dto;

import com.oana.campusconnect.models.User;

import java.time.LocalDateTime;

public class UserResponse {
    public long id;
    public String username;
    public String email;
    public String studyProgram;
    public LocalDateTime createdAt;

    public UserResponse(User u) {
        this.id=u.getID();
        this.username=u.getUsername();
        this.email=u.getEmail();
        this.studyProgram=u.getStudyProgram();
       this.createdAt=u.getCreatedAt();
    }
}

