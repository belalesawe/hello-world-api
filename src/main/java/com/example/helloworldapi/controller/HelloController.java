package com.example.helloworldapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/")
    public Map<String, String> hello(@RequestParam(name = "name", required = false) String name) {
        String greetingName = name;

        if (greetingName != null) {
            greetingName = greetingName.strip();
        }

        if (greetingName == null || greetingName.isBlank()) {
            greetingName = "World";
        }

        String message = "Hello " + greetingName + "!";
        return Map.of("message", message);
    }
}
