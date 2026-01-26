package com.example.helloworldapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public GreetingResponse greeting(@RequestParam(name = "name", required = false) String name) {
        String trimmedName = (name == null || name.trim().isEmpty()) ? "World" : name.trim();
        return new GreetingResponse("Hello " + trimmedName + "!");
    }

    public record GreetingResponse(String message) {
    }
}
