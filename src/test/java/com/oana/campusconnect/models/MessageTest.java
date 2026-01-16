package com.oana.campusconnect.models;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class MessageTest {

    @Test
void constructor_shouldSetFieldsCorrectly () {
        LocalDateTime now=LocalDateTime.now();
        Message m=new Message(1, 2, 3, "content", now);
        assertEquals(1, m.getID());
        assertEquals(2, m.getSenderID());
        assertEquals(3, m.getReceiverID());
        assertEquals("content", m.getContent());
    }
}
