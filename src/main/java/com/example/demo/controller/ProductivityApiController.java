// src/main/java/com/example/demo/controller/ProductivityApiController.java
package com.example.demo.controller;

import com.example.demo.dto.EventDTO;
import com.example.demo.entity.User;
import com.example.demo.repository.TodoItemRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// @RestController is different from @Controller. It tells Spring that methods in this class
// will return raw data (like JSON), not an HTML page name.
@RestController
@RequestMapping("/api") // All URLs in this controller will start with /api
public class ProductivityApiController {

    @Autowired
    private TodoItemRepository todoItemRepository;
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/productivity-data")
    public List<EventDTO> getProductivityData() {
        // 1. Get the currently logged-in user.
        User user = getCurrentUser();

        // 2. Use our new repository method to get the data from the database.
        List<Map<String, Object>> dailyCounts = todoItemRepository.countCompletedTasksPerDay(user);

        // 3. Convert this raw data into the clean EventDTO format that the calendar needs.
        return dailyCounts.stream()
                .map(item -> {
                    LocalDate date = (LocalDate) item.get("date");
                    Long count = (Long) item.get("count");
                    String title = count + (count > 1 ? " tasks done" : " task done");
                    return new EventDTO(title, date.toString());
                })
                .collect(Collectors.toList());
    }
    
    // Helper method to get the current user
    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        return userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new RuntimeException("User Not Found"));
    }
}