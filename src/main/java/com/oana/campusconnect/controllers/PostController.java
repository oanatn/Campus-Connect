package com.oana.campusconnect.controllers;

import com.oana.campusconnect.dto.CreatePostRequest;
import com.oana.campusconnect.dto.PostResponse;
import com.oana.campusconnect.dto.UpdatePostRequest;
import com.oana.campusconnect.exceptions.BadFilterException;
import com.oana.campusconnect.models.Post;
import com.oana.campusconnect.security.SecurityUser;
import com.oana.campusconnect.services.PostService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {
    private final PostService posts;

    public PostController(PostService s) {
        this.posts=s;
    }

    @PostMapping
public PostResponse create(@RequestBody CreatePostRequest req, @AuthenticationPrincipal SecurityUser principal) {
return new PostResponse(posts.createPost(principal.getDomainUser().getID(), req.title, req.content, req.subject, req.category));
    }

    @GetMapping
    public List<PostResponse> showAll() {
        return posts.showAll().stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public PostResponse byId(@PathVariable long id) {
        Post p=posts.findById(id).orElseThrow(() -> new RuntimeException("Post not found"));
        return toResponse(p);
    }

@GetMapping("/filter")
public List<PostResponse> filter(@RequestParam String subject, @RequestParam String category) throws BadFilterException {
        return posts.filter(subject, category).stream().map(this::toResponse).toList();
}

    private PostResponse toResponse(Post p) {
        PostResponse r = new PostResponse(p);
        return r;
        }

        @DeleteMapping("/{id}")
public void delete(@PathVariable long id, @AuthenticationPrincipal SecurityUser principal) {
long userId=principal.getDomainUser().getID();
boolean isadmin=principal.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
posts.deletePost(id, userId, isadmin);
        }

        @PutMapping("/{id}")
public PostResponse updatePost(@PathVariable long id, @RequestBody UpdatePostRequest req, @AuthenticationPrincipal SecurityUser principal) {
long userId=principal.getDomainUser().getID();
Post updated=posts.updatePost(id, userId, req.title, req.content);
return new PostResponse(updated);
        }

}

