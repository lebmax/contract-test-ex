package com.example.contract_test_ex;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {

    @GetMapping("/users/{id}")
    public Map<String, Object> getUser(@PathVariable String id) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("name", "John Doe");
        response.put("email", "john.doe@example.com");
        return response;
    }

    @PostMapping("/users")
    public Map<String, Object> createUser(@RequestBody Map<String, Object> user) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", "123");
        response.put("name", user.get("name"));
        response.put("email", user.get("email"));
        response.put("status", "created");
        return response;
    }
}