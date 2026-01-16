package com.oana.campusconnect.models;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class PostTest {

    @Test
    void constructor_shouldSetFieldsCorrectly() {
        LocalDateTime now = LocalDateTime.now();

        Post p = new Post(
                1,
                2,
                "Test Title",
                "Test Content",
                now,
                now,
                "Java",
                "Question"
        );

        assertEquals(1, p.getID());
        assertEquals(2, p.getAuthorID());
        assertEquals("Test Title", p.getTitle());
        assertEquals("Test Content", p.getContent());
        assertEquals("Math", p.getSubject());
        assertEquals("General", p.getCategory());
    }
}
