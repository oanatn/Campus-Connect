package com.oana.campusconnect.models;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class CommentTest {

    @Test
void constructor_shouldSetFieldsCorrectly () {
        LocalDateTime now=LocalDateTime.now();
        Comment c=new Comment(1, 2, 3, "content", now, now);
        assertEquals(1, c.getID());
        assertEquals(2, c.getAuthorID());
        assertEquals(3, c.getPostID());
        assertEquals("content", c.getContent());
    }
}

