// src/main/java/com/example/demo/controller/TodoController.java
package com.example.demo.controller;

import com.example.demo.entity.TodoItem;
import com.example.demo.entity.User;
import com.example.demo.repository.TodoItemRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.LocalDate;

@Controller
public class TodoController {

    @Autowired
    private TodoItemRepository todoItemRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String index(Model model) {
        User user = getCurrentUser();
        model.addAttribute("todos", todoItemRepository.findByUser(user));
        return "index";
    }

    // --- THIS METHOD WAS MISSING ---
    /**
     * This method handles GET requests for the "/calendar" URL.
     * It simply returns the string "calendar", which tells Thymeleaf to
     * render the "calendar.html" template.
     */
    @GetMapping("/calendar")
    public String showCalendarPage() {
        return "calendar";
    }

    @PostMapping("/add")
    public String addTodo(@RequestParam String description) {
        User user = getCurrentUser();
        TodoItem newTodo = new TodoItem();
        newTodo.setDescription(description);
        newTodo.setUser(user);
        todoItemRepository.save(newTodo);
        return "redirect:/";
    }

    @PostMapping("/toggle/{id}")
    public String toggleTodo(@PathVariable Long id) {
        TodoItem todo = todoItemRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid todo Id:" + id));
        boolean isNowComplete = !todo.isCompleted();
        todo.setCompleted(isNowComplete);
        if (isNowComplete) {
            todo.setCompletedAt(LocalDate.now());
        } else {
            todo.setCompletedAt(null);
        }
        todoItemRepository.save(todo);
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        todoItemRepository.deleteById(id);
        return "redirect:/";
    }

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        return userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new RuntimeException("User Not Found"));
    }
}