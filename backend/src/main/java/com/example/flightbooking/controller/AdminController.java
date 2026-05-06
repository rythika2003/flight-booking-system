
package com.example.flightbooking.controller;

import com.example.flightbooking.entity.User;
import com.example.flightbooking.entity.Status;
import com.example.flightbooking.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    // ---------------- STATS ----------------
    @GetMapping("/stats")
    public Map<String, Long> getStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put("totalUsers", userRepository.count());
        stats.put("activeUsers", userRepository.countByStatus(Status.ACTIVE));
        stats.put("blockedUsers", userRepository.countByStatus(Status.BLOCKED));

        return stats;
    }

    // ---------------- USERS ----------------
    @GetMapping("/users")
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    // ---------------- BLOCK ----------------
    @PutMapping("/block/{id}")
    public Map<String, String> blockUser(@PathVariable Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setStatus(Status.BLOCKED);
        userRepository.save(user);

        Map<String, String> res = new HashMap<>();
        res.put("message", "User blocked");
        return res;
    }

    // ---------------- UNBLOCK ----------------
    @PutMapping("/unblock/{id}")
    public Map<String, String> unblockUser(@PathVariable Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setStatus(Status.ACTIVE);
        userRepository.save(user);

        Map<String, String> res = new HashMap<>();
        res.put("message", "User unblocked");
        return res;
    }
}