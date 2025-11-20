package com.rodrigo.springboot.project.services;

import java.util.List;
import java.util.Optional;

import com.rodrigo.springboot.project.entities.User;

public interface UserService {
    
    public List<User> findAll();

    public Optional<User> findById(Long userId);

    public Optional<User> save(User user);

    public Optional<User> update(Long userId, User user);

    public void delete(Long userId);

}
