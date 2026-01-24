package com.example.helloworldapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/")
    public Map<String, String> hello(@RequestParam(name = "name", required = false) String name) {
        Map<String, String> response = new HashMap<>();

        // Trim whitespace from name parameter if present
        if (name != null) {
            name = name.trim();
        }

        // Check if name is null or blank after trimming
        if (name == null || name.isEmpty()) {
            response.put("message", "Hello World!");
        } else {
            response.put("message", "Hello " + name + "!");
        }

        return response;
    }

}
