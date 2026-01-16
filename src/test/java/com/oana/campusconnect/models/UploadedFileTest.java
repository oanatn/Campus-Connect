package com.oana.campusconnect.models;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class UploadedFileTest {

    @Test
    void constructor_shouldSetFieldsCorrectly () {
        LocalDateTime now=LocalDateTime.now();
        UploadedFile f=new UploadedFile(1, 2, 3, "path", "name", now);
        assertEquals(1, f.getID());
        assertEquals(2, f.getUploaderID());
        assertEquals(3, f.getPostID());
        assertEquals("path",  f.getFilePath());
        assertEquals("name", f.getFilename());
    }
}

