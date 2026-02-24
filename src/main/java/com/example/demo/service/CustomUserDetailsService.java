// src/main/java/com/example/demo/service/CustomUserDetailsService.java
package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

// @Service marks this as a service component, making it available for dependency injection.
@Service
public class CustomUserDetailsService implements UserDetailsService {

    // @Autowired tells Spring to inject an instance of our UserRepository bean here.
    @Autowired
    private UserRepository userRepository;

    // This is the single method that Spring Security will call during the authentication process.
    // When a user submits the login form, Spring Security takes the username and passes it to this method.
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. We use our repository to find the user in our database.
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        // 2. We convert our application's User object into a UserDetails object that Spring Security can use.
        // It requires the username, the HASHED password, and a list of authorities (roles).
        return new org.springframework.security.core.userdetails.User(
            user.getUsername(),
            user.getPassword(),
            new ArrayList<>() // We are not using roles in this app, so we provide an empty list.
        );
    }
}