package com.example.helloworldapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/")
    public Map<String, String> hello(@RequestParam(name = "name", required = false) String name) {
        // If name is null or blank after trimming, return default greeting
        if (name == null || name.isBlank()) {
            return Map.of("message", "Hello World!");
        }

        // Trim whitespace and return personalized greeting
        String trimmedName = name.trim();
        return Map.of("message", "Hello " + trimmedName + "!");
    }
}
