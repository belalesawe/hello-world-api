package com.example.helloworldapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public GreetingResponse greeting(@RequestParam(name = "name", required = false) String name) {
        // Match Flask behavior: default to "World" when name parameter is absent
        // Apply trimming to the name (equivalent to Python's .strip())
        String effectiveName = (name == null) ? "World" : name.trim();

        // Handle edge case: if name is present but becomes empty after trimming
        // Flask would return "Hello !" in this case, but we'll match that behavior
        if (name != null && effectiveName.isEmpty()) {
            effectiveName = "";
        }

        String message = "Hello " + effectiveName + "!";
        return new GreetingResponse(message);
    }

    // Java Record for type-safe, immutable response structure
    // Spring's Jackson will automatically serialize this to JSON
    public record GreetingResponse(String message) {}
}
