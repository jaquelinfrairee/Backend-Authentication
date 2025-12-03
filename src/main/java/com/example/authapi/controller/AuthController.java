package com.example.authapi.controller;

import com.example.authapi.dto.AuthResponse;
import com.example.authapi.dto.LoginRequest;
import com.example.authapi.dto.RegisterRequest;
import com.example.authapi.model.User;
import com.example.authapi.security.JwtService;
import com.example.authapi.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    // ---------------- Register ----------------
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        // Register user
        User user = authService.register(request);

        // Generate JWT token using user's email
        String token = jwtService.generateToken(user.getEmail());

        // Return token in response
        return ResponseEntity.ok(AuthResponse.builder()
                .token(token)
                .build());
    }

    // ---------------- Login ----------------
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        // Authenticate user
        User user = authService.login(request.getEmail(), request.getPassword());

        // Generate JWT token
        String token = jwtService.generateToken(user.getEmail());

        // Return token in response
        return ResponseEntity.ok(AuthResponse.builder()
                .token(token)
                .build());
    }
}
