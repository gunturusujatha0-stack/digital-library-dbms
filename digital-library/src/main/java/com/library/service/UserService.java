package com.library.service;

import com.library.entity.User;
import com.library.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    // Get all users
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    // Get user by id
    public User getUserById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Add user
    public User saveUser(User user) {
        return repository.save(user);
    }

    // Update user
    public User updateUser(Long id, User user) {

        User existingUser = repository.findById(id).orElse(null);

        if (existingUser != null) {

            existingUser.setUsername(user.getUsername());
            existingUser.setEmail(user.getEmail());
            existingUser.setPassword(user.getPassword());
            existingUser.setRole(user.getRole());

            return repository.save(existingUser);
        }

        return null;
    }

    // Delete user
    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}