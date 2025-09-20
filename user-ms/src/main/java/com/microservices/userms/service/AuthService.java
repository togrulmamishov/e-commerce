package com.microservices.userms.service;

import com.microservices.userms.dto.request.LoginRequest;
import com.microservices.userms.dto.request.RefreshTokenRequest;
import com.microservices.userms.dto.request.UserRequest;
import com.microservices.userms.dto.response.LoginResponse;
import com.microservices.userms.mapper.AuthMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserService userService;
    private final KeycloakService keycloakService;

    @Transactional
    public void registerUser(UserRequest request) {
        userService.createUser(request);
        keycloakService.createUser(request);
    }

    public LoginResponse login(LoginRequest request) {
        var tokenResponse = keycloakService.login(request);

        return AuthMapper.INSTANCE.toLoginResponse(tokenResponse);
    }

    public LoginResponse refreshToken(RefreshTokenRequest request) {
        var tokenResponse = keycloakService.refreshToken(request.getRefreshToken());

        return AuthMapper.INSTANCE.toLoginResponse(tokenResponse);
    }
}
