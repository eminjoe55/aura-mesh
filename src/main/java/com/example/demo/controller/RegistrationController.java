// src/main/java/com/example/demo/controller/RegistrationController.java
package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegistrationController {

    @Autowired
    private UserService userService;

    // This method handles GET requests to show the registration form.
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        // We add an empty User object to the model to bind with the form fields.
        model.addAttribute("user", new User());
        return "register"; // Returns the register.html template
    }

    // This method handles POST requests to process the registration form submission.
    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user, RedirectAttributes redirectAttributes) {
        try {
            userService.save(user);
            // Add a success message to be displayed on the login page after redirect.
            redirectAttributes.addFlashAttribute("successMessage", "Registration successful! Please log in.");
            return "redirect:/login"; // Redirect to the login page on success.
        
        } catch (Exception e) {
            // If the username already exists, add an error message and show the form again.
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/register";
        }
    }
}