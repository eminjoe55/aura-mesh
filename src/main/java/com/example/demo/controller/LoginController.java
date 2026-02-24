// src/main/java/com/example/demo/controller/LoginController.java
package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// @Controller marks this class as a web controller, capable of handling HTTP requests.
@Controller
public class LoginController {

    // @GetMapping("/login") maps HTTP GET requests for the "/login" URL to this method.
    @GetMapping("/login")
    public String login() {
        // The string "login" returned here is the name of the HTML file in the
        // templates folder (without the .html extension) that should be rendered.
        return "login";
    }
}