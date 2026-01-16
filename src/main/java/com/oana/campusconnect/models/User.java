package com.oana.campusconnect.models;

import java.io.Serializable;
import java.time.LocalDateTime;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;


    public User(long id, String name, String email, String passwd, String prog, LocalDateTime date, int role) {
        this.ID=id;
        this.username=name;
        this.email=email;
        this.password=passwd;
        this.studyProgram=prog;
        this.createdAt=date;
        this.role=role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    private long ID;

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStudyProgram() {
        return studyProgram;
    }

    public void setStudyProgram(String studyProgram) {
        this.studyProgram = studyProgram;
    }

    private String username;
    private String email;
    private String password;
    private String studyProgram;
    private LocalDateTime createdAt;
    private int role;



    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        this.role = role;
    }
}

