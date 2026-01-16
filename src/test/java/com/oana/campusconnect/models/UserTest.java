package com.oana.campusconnect.models;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void constructor_shouldSetFieldsCorrectly () {
        LocalDateTime now=LocalDateTime.now();
        User u=new User(1, "name", "email", "pass", "cs", now, 0);
        assertEquals(1, u.getID());
        assertEquals("name", u.getUsername());
        assertEquals("email", u.getEmail());
        assertEquals("pass", u.getPassword());
        assertEquals("cs", u.getStudyProgram());
        assertEquals(0, u.getRole());
    }
}

