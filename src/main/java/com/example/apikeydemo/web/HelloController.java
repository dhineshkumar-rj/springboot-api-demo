package com.example.apikeydemo.web;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public Map<String, Object> hello(Authentication auth) {
        return Map.of(
                "message", "Hello, API key authenticated request!",
                "principal", auth != null ? auth.getName() : "anonymous"
        );
    }
}
