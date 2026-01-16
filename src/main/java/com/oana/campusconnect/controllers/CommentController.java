package com.oana.campusconnect.controllers;


import com.oana.campusconnect.dto.CommentResponse;
import com.oana.campusconnect.dto.CreateCommentRequest;
import com.oana.campusconnect.dto.UpdateCommentRequest;
import com.oana.campusconnect.exceptions.NotFoundException;
import com.oana.campusconnect.models.Comment;
import com.oana.campusconnect.security.SecurityUser;
import com.oana.campusconnect.services.CommentService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentController {
private final CommentService comments;

public CommentController(CommentService s) {
    this.comments=s;
}

@PostMapping
    public CommentResponse create(@RequestBody CreateCommentRequest req, @AuthenticationPrincipal SecurityUser principal) {
    return new CommentResponse(comments.createComment(principal.getDomainUser().getID(), req.postId, req.content));
}

@GetMapping("/post/{postId}")
public List<CommentResponse> byPost(@PathVariable long postId) {
    return comments.showCommentsByPost(postId).stream().map(CommentResponse::new).toList();
}

@DeleteMapping("/{id}")
    public void delete(@PathVariable long id, @AuthenticationPrincipal SecurityUser principal) {
    long userId=principal.getDomainUser().getID();
    boolean isadmin=principal.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    comments.deleteComment(id, userId, isadmin);
}

@PutMapping("/{id}")
    public CommentResponse update(@PathVariable long id, @RequestBody UpdateCommentRequest req, @AuthenticationPrincipal SecurityUser principal) {
    long userId=principal.getDomainUser().getID();
    Comment updated=comments.updateComment(id, userId, req.content);
    return new CommentResponse(updated);
}

    @GetMapping("/{id}")
    public CommentResponse byId(@PathVariable long id) throws NotFoundException {
        Comment c = comments.findById(id);
        return new CommentResponse(c);
    }
}

