package com.oana.campusconnect.models;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ReportTest {

    @Test
    void constructor_shouldSetFieldsCorrectly () {
        LocalDateTime now=LocalDateTime.now();
        Report r=new Report(1, 2, "type", 3, "reason", "open", now);
        assertEquals(1, r.getID());
        assertEquals(2, r.getSenderID());
        assertEquals("type", r.getTargetType());
        assertEquals(3, r.getTargetID());
        assertEquals("reason", r.getReason());
        assertEquals("open", r.getStatus());
    }
}

