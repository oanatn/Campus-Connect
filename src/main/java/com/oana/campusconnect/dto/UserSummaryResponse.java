package com.oana.campusconnect.dto;

import com.oana.campusconnect.models.User;

/**
 * A minimal user representation safe to return to other users.
 */
public class UserSummaryResponse {
    public long id;
    public String username;
    public String studyProgram;

    public UserSummaryResponse(User u) {
        this.id = u.getID();
        this.username = u.getUsername();
        this.studyProgram = u.getStudyProgram();
    }
}
