// src/main/java/com/example/demo/repository/UserRepository.java
package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional; // Make sure this import is present

public interface UserRepository extends JpaRepository<User, Long> {

    // This is the corrected method signature. It MUST return Optional<User>.
    Optional<User> findByUsername(String username);
}