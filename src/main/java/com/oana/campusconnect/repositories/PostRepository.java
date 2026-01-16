package com.oana.campusconnect.repositories;

import com.oana.campusconnect.models.Post;

import java.util.List;
import java.util.Optional;


public interface PostRepository {
public Post save(Post p);
public Optional<Post> findByTitle(String title);
public List<Post> findAllPosts();
public List<Post> findByTags(String subject, String category);
public Optional<Post> findById(long id);
public void update(Post p);
public void delete(long id);
}

