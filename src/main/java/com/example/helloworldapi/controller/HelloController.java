package com.example.helloworldapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    /**
     * Response object for the hello endpoint.
     * Using a record provides immutability and concise syntax.
     */
    public record HelloResponse(String message) {}

    /**
     * Handles GET requests to the root endpoint.
     * Returns a personalized greeting with optional name parameter.
     *
     * Behavior:
     * - GET / returns {"message": "Hello World!"}
     * - GET /?name=Alice returns {"message": "Hello Alice!"}
     * - GET /?name=%20Alice%20 returns {"message": "Hello Alice!"} (trimmed)
     *
     * @param name Optional name parameter. When null or empty after trimming, defaults to "World".
     * @return HelloResponse with greeting message
     */
    @GetMapping("/")
    public HelloResponse hello(@RequestParam(name = "name", required = false) String name) {
        // Only trim user-provided values, not the default "World"
        // This matches Flask's semantic intent: strip() is applied to the variable,
        // but the default 'World' has no whitespace to strip
        String greeting;
        if (name == null || name.trim().isEmpty()) {
            greeting = "Hello World!";
        } else {
            greeting = "Hello " + name.trim() + "!";
        }

        return new HelloResponse(greeting);
    }
}
