package com.oana.campusconnect.repositories;

import com.oana.campusconnect.models.Comment;

import java.util.List;
import java.util.Optional;

public interface CommentRepository {
    public Comment save(Comment c);
    public Optional<Comment> findById(long x);
    List<Comment> findCommentsByPost(long postId);
    public void delete(long id);
    public void update(Comment c);
}

