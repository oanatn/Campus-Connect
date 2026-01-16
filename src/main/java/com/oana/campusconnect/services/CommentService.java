package com.oana.campusconnect.services;

import com.oana.campusconnect.exceptions.NotFoundException;
import com.oana.campusconnect.models.Comment;
import com.oana.campusconnect.repositories.CommentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommentService {
private final CommentRepository rep;

public CommentService(CommentRepository r) {
    this.rep=r;
}

public Comment createComment(long author, long postID, String content) {
    if (content.isBlank())
        throw new IllegalArgumentException("The comment field must not be empty");
    Comment c=new Comment(0, author, postID, content, LocalDateTime.now(), LocalDateTime.now());
    rep.save(c);
    return c;
}

public List<Comment> showCommentsByPost(long ID) {
    List<Comment> res=rep.findCommentsByPost(ID);
    return res;
}

public void deleteComment(long commentId, long requestingId, boolean isadmin) {
    Comment c=rep.findById(commentId).orElseThrow(() -> new RuntimeException("Comment not found"));
    if (c.getAuthorID()!=requestingId && !isadmin)
        throw new RuntimeException("Error: not allowed to delete this comment");
    rep.delete(commentId);
}

public Comment findById(long x) throws NotFoundException {
    Comment c=rep.findById(x).orElseThrow(() -> new NotFoundException());
    return c;
}


public Comment updateComment(long commentId, long requestingId, String newContent) {
    Comment c= rep.findById(commentId).orElseThrow(() -> new RuntimeException("Comment not found"));
if (c.getAuthorID()!=requestingId)
    throw new RuntimeException("Error: not allowed to delete this comment");
c.setContent(newContent);
c.setUpdatedAt(LocalDateTime.now());
rep.update(c);
return c;
}

}

