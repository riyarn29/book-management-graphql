package com.example.bookmanagement.controller;

import com.example.bookmanagement.dto.LoginRequest;
import com.example.bookmanagement.dto.LoginResponse;
import com.example.bookmanagement.dto.RegisterRequest;
import com.example.bookmanagement.service.AuthService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @MutationMapping
    public String register(@Argument("input") RegisterRequest request) {
        return authService.register(request);
    }

    @MutationMapping
    public LoginResponse login(@Argument("input") LoginRequest request) {
        return authService.login(request);
    }
}