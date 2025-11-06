package com.demo.hackathon.service;

import com.demo.hackathon.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private List<User> users = new ArrayList<>();

    // Add a user
    public User addUser(User user) {
        users.add(user);
        return user;
    }

    // Get all users
    public List<User> getAllUsers() {
        return users;
    }

    // Find user by id
    public Optional<User> getUserById(Long id) {
        return users.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    // Delete user by id
    public boolean deleteUser(Long id) {
        return users.removeIf(u -> u.getId().equals(id));
    }
}
