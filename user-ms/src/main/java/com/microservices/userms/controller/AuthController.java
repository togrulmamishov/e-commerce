package com.microservices.userms.controller;

import com.microservices.userms.dto.request.LoginRequest;
import com.microservices.userms.dto.request.RefreshTokenRequest;
import com.microservices.userms.dto.request.UserRequest;
import com.microservices.userms.dto.response.LoginResponse;
import com.microservices.userms.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("register")
    public String registerUser(@RequestBody UserRequest request) {
        authService.registerUser(request);
        return "User registered successfully";
    }

    @PostMapping("login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("refresh-token")
    public LoginResponse refreshToken(@RequestBody RefreshTokenRequest request) {
        return authService.refreshToken(request);
    }
}
