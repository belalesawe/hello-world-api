package com.example.helloworldapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public HelloResponse greet(@RequestParam(name = "name", required = false) String name) {
        // Replicate Flask's behavior: get('name', 'World').strip()
        // If name is null (parameter not provided), use 'World'
        // If name is provided, trim it
        String greetingName = (name == null) ? "World" : name.strip();

        String message = String.format("Hello %s!", greetingName);
        return new HelloResponse(message);
    }

    // Response record - idiomatic Java 21 for immutable DTOs
    public record HelloResponse(String message) {}
}
