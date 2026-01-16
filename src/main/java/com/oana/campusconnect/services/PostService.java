package com.oana.campusconnect.services;

import com.oana.campusconnect.exceptions.BadFilterException;
import com.oana.campusconnect.models.Post;
import com.oana.campusconnect.repositories.PostRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class PostService {
    private final PostRepository rep;

    public PostService(PostRepository r) {
        this.rep=r;
    }

    public Post createPost(long userID, String title, String content, String subject, String category) {
        if (title.isBlank() || content.isBlank())
            throw new  IllegalArgumentException("Please provide a title and the post text:");
        Post p=new Post(0, userID, title, content, LocalDateTime.now(), LocalDateTime.now(), subject, category);
        rep.save(p);
        return p;
    }

    public List<Post> showAll() {
        return rep.findAllPosts();
    }

    public List<Post> filter(String subject, String category) throws BadFilterException {
        List<Post> res=rep.findByTags(subject, category);
        if (res.isEmpty())
            throw new BadFilterException();
        return res;
    }

    public Optional<Post> findById(long ID) {
        return rep.findById(ID);
    }

    public Optional<Post> findByTitle(String title) {
        return rep.findByTitle(title);
    }

public void deletePost(long postId, long requestingId, boolean isadmin) {
Post p=rep.findById(postId).orElseThrow(() -> new RuntimeException("Post not found."));
if (p.getAuthorID()!=requestingId && !isadmin)
    throw new RuntimeException("This user is not allowed to delete this post.");
rep.delete(postId);
}

public Post updatePost(long postId, long requestingId, String newTitle, String newContent) {
        Post p=rep.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));
        if (p.getAuthorID()!=requestingId)
            throw new RuntimeException("Error: you cannot edit this post.");
        if (newTitle==null || newTitle.isBlank() || newContent==null || newContent.isBlank())
            throw new RuntimeException("The title and content must not be null.");
        p.setTitle(newTitle);
        p.setContent(newContent);
        p.setUpdatedAt(LocalDateTime.now());
        rep.update(p);
        return p;
}

}

