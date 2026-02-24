// src/main/java/com/example/demo/service/UserService.java
package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Saves a new user to the database.
     * @param user The user object to be saved.
     * @return The saved user.
     * @throws Exception if the username already exists.
     */
    public User save(User user) throws Exception {
        // Check if a user with the given username already exists.
        // .isPresent() returns true if the Optional contains a value.
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new Exception("User with username '" + user.getUsername() + "' already exists.");
        }

        // Create a new User entity to ensure we only save what we need.
        User newUser = new User();
        newUser.setUsername(user.getUsername());
        
        // IMPORTANT: Always encode the password before saving it to the database!
        newUser.setPassword(passwordEncoder.encode(user.getPassword()));

        // Save the new user to the database using the repository.
        return userRepository.save(newUser);
    }
}