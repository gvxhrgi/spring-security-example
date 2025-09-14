package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class PublicController {

    @GetMapping("/hello")
    public String publicHello() {
        return "Hello from public endpoint!";
    }

    @GetMapping("/info")
    public String publicInfo() {
        return "This is public information accessible to everyone.";
    }
}