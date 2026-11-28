package com.apexcare.auth.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.apexcare.auth.dto.LoginRequest;
import com.apexcare.auth.dto.RegisterRequest;
import com.apexcare.auth.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody RegisterRequest request) {

        String result = userService.register(request);

        if (result.equals("Username already exists") ||
            result.equals("Email already exists")) {

            return ResponseEntity.badRequest().body(result);
        }

        return ResponseEntity.ok(result);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request) {

        String result = userService.login(
                request.getUsername(),
                request.getPassword()
        );

        if (result.equals("Invalid username or password")) {
            return ResponseEntity.status(401).body(result);
        }

        Map<String, String> response = new HashMap<>();

        response.put("token", result);
        response.put("message", "Login successful");

        return ResponseEntity.ok(response);
    }
}