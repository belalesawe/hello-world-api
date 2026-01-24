package com.example.helloworldapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public HelloResponse greet(@RequestParam(name = "name", required = false) String name) {
        // Per specification: if name is null or blank after trimming, use 'World'
        // Otherwise, use the trimmed name
        String greetingName = (name == null || name.strip().isEmpty()) ? "World" : name.strip();

        String message = String.format("Hello %s!", greetingName);
        return new HelloResponse(message);
    }

    // Response record - idiomatic Java 21 for immutable DTOs
    public record HelloResponse(String message) {}
}
