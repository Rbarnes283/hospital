package com.example.hospital.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500", "http://localhost:8081", "http://localhost:3000", "*"})
public class WelcomeController {

    @GetMapping("/api/welcome")
    public Map<String, String> getWelcomeMessage() {
        return Map.of("message", "Welcome to Sunshine Hospital — Caring for you, always!");
    }
}
