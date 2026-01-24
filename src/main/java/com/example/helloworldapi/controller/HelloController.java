package com.example.helloworldapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/")
    public Map<String, String> hello(@RequestParam(name = "name", required = false) String name) {
        // Match Flask behavior: default to "World" if name is not provided
        // If name is provided, trim it (even if it becomes empty after trimming)
        String processedName;
        if (name == null) {
            processedName = "World";
        } else {
            processedName = name.trim();
        }

        return Map.of("message", "Hello " + processedName + "!");
    }
}
