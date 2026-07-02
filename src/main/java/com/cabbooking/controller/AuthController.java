package com.cabbooking.controller;

import com.cabbooking.dto.LoginRequest;
import com.cabbooking.dto.SignupRequest;
import com.cabbooking.entity.User;
import com.cabbooking.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    // Constructor Injection
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // =========================
    // Register New User
    // =========================
    @PostMapping("/signup")
    public User signup(@RequestBody SignupRequest request) {
        return userService.registerUser(request);
    }

    // =========================
    // Login User
    // =========================
    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {
        return userService.loginUser(request);
    }
}