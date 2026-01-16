package com.oana.campusconnect.repositories;

import com.oana.campusconnect.models.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    public User save(User user);
    public Optional<User> findById(long x);
    public Optional<User> findByUsername(String name);
    public void delete(long id);
    public List<User> findAll();
}

