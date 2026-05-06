package com.example.flightbooking.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin("*")
public class UserController {

    // ---------------- TEST API ----------------
    @GetMapping("/test")
    public String test() {
        return "User API Working";
    }
}