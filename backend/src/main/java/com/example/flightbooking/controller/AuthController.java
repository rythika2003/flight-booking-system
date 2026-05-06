
package com.example.flightbooking.controller;

import com.example.flightbooking.entity.User;
import com.example.flightbooking.entity.Status;
import com.example.flightbooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody User user) {

        Map<String, String> response = new HashMap<>();

        if (userRepository.existsByEmail(user.getEmail())) {
            response.put("message", "Email already exists");
            return response;
        }

        user.setRole("USER");
        user.setStatus(Status.ACTIVE);

        userRepository.save(user);

        response.put("message", "User registered successfully");
        return response;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody User loginRequest) {

        Map<String, String> response = new HashMap<>();

        Optional<User> userOpt = userRepository.findByEmail(loginRequest.getEmail());

        if (userOpt.isEmpty()) {
            response.put("message", "User not found");
            return response;
        }

        User user = userOpt.get();

        if (!user.getPassword().equals(loginRequest.getPassword())) {
            response.put("message", "Invalid password");
            return response;
        }

        if (user.getStatus() == Status.BLOCKED) {
            response.put("message", "User is blocked");
            return response;
        }

        response.put("message", "Login successful");
        response.put("role", user.getRole());

        return response;
    }
}