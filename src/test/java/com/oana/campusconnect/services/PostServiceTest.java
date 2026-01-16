package com.oana.campusconnect.services;

import com.oana.campusconnect.exceptions.BadFilterException;
import com.oana.campusconnect.models.Post;
import com.oana.campusconnect.repositories.PostRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.Collections;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    @InjectMocks
    private PostService postService;

    @Test
    void createPost_shouldThrowWhenTitleIsBlank() {
        long userId = 1L;

        assertThrows(IllegalArgumentException.class, () ->
                postService.createPost(userId, "   ", "content", "Math", "General")
        );
    }

    @Test
    void filter_shouldThrowBadFilterExceptionWhenNoPostsFound() {
        String subject = "Math";
        String category = "General";

        when(postRepository.findByTags(subject, category))
                .thenReturn(Collections.emptyList());

        assertThrows(BadFilterException.class, () ->
                postService.filter(subject, category)
        );
    }

    @Test
    void createPost_shouldReturnPostWhenValid() {
        long userId = 1L;
        String title = "Valid title";
        String content = "Some content";
        String subject = "Math";
        String category = "General";
        Post p = postService.createPost(userId, title, content, subject, category);

        assertNotNull(p);
        assertEquals(title, p.getTitle());
        assertEquals(content, p.getContent());
        assertEquals(userId, p.getAuthorID());
    }

}

