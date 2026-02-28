package com.jwt.security.controller;

import com.jwt.security.dto.AuthRequest;
import com.jwt.security.dto.AuthResponse;
import com.jwt.security.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    @Autowired
    private JwtService jwtService;

    @PostMapping("/auth/login")
    public AuthResponse authenticate(@RequestBody AuthRequest request) {
        if ("password123".equals(request.getPassword())) {
            String token = jwtService.generateToken(request.getUsername());
            return new AuthResponse(token);
        }
        throw new RuntimeException("Invalid Credentials");
    }
}