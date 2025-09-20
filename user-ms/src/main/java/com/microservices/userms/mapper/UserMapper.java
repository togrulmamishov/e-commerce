package com.microservices.userms.mapper;

import com.microservices.userms.dto.request.UserRequest;
import com.microservices.userms.dto.response.UserResponse;
import com.microservices.userms.entity.User;

import java.time.LocalDateTime;
import java.util.List;

public enum UserMapper {
    INSTANCE;

    public User toEntity(UserRequest userRequest) {
        return User.builder()
                .username(userRequest.getUsername())
                .firstName(userRequest.getFirstName())
                .lastName(userRequest.getLastName())
                .email(userRequest.getEmail())
                .createdAt(LocalDateTime.now())
                .active(true)
                .build();
    }

    public UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .build();
    }

    public List<UserResponse> toResponseList(List<User> users) {
        return users.stream()
                .map(this::toResponse)
                .toList();
    }
}
