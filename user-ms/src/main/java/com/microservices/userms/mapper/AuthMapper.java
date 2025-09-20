package com.microservices.userms.mapper;

import com.microservices.userms.dto.response.LoginResponse;
import org.keycloak.representations.AccessTokenResponse;

public enum AuthMapper {
    INSTANCE;

    public LoginResponse toLoginResponse(AccessTokenResponse tokenResponse) {
        return LoginResponse.builder()
                .accessToken(tokenResponse.getToken())
                .refreshToken(tokenResponse.getRefreshToken())
                .ttl(tokenResponse.getExpiresIn())
                .build();
    }
}
