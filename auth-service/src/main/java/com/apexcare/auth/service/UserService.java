package com.apexcare.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.apexcare.auth.dto.RegisterRequest;
import com.apexcare.auth.entity.User;
import com.apexcare.auth.repository.UserRepository;
import com.apexcare.auth.security.JWTService;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JWTService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String register(RegisterRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            return "Username already exists";
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already exists";
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        // Store encrypted password
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        if (request.getRole() == null || request.getRole().isBlank()) {
            user.setRole("USER");
        } else {
            user.setRole(request.getRole());
        }

        userRepository.save(user);

        return "User registered successfully";
    }

    public String login(String username, String password) {

        User user = userRepository.findByUsername(username)
                .orElse(null);

        if (user == null) {
            return "Invalid username or password";
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            return "Invalid username or password";
        }

        return jwtService.generateToken(
                user.getUsername(),
                user.getRole()
        );
    }
}