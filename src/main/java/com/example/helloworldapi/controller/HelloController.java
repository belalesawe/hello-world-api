package com.example.helloworldapi.controller;

import com.example.helloworldapi.dto.HelloResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public HelloResponse hello(@RequestParam(name = "name", required = false) String name) {
        String greetingName = name;

        if (greetingName != null) {
            greetingName = greetingName.strip();
        }

        if (greetingName == null || greetingName.isBlank()) {
            greetingName = "World";
        }

        String message = "Hello " + greetingName + "!";
        return new HelloResponse(message);
    }
}
