package com.example.helloworldapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/")
    public Map<String, String> hello(@RequestParam(name = "name", required = false) String name) {
        String greetingName = "World";

        if (name != null) {
            String trimmedName = name.trim();
            if (!trimmedName.isEmpty()) {
                greetingName = trimmedName;
            }
        }

        return Map.of("message", "Hello " + greetingName + "!");
    }
}
