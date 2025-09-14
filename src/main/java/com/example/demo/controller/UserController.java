package com.example.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @GetMapping("/profile")
    public String userProfile(Authentication auth) {
        return "User profile for: " + auth.getName() + " with roles: " + auth.getAuthorities();
    }

    @GetMapping("/dashboard")
    public String userDashboard() {
        return "Welcome to user dashboard!";
    }
}