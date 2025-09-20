package com.microservices.userms.service;

import com.microservices.userms.dto.response.UserResponse;
import com.microservices.userms.mapper.UserMapper;
import com.microservices.userms.repository.UserRepository;
import com.microservices.userms.dto.request.UserRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final KeycloakService keycloakService;

    @Transactional(propagation = Propagation.REQUIRED)
    public void createUser(UserRequest request) {
        var user = UserMapper.INSTANCE.toEntity(request);
        keycloakService.createUser(request);

        userRepository.save(user);
    }

    public List<UserResponse> getAllUsers() {
        return UserMapper.INSTANCE.toResponseList(userRepository.findAll());
    }

    public UserResponse getUserByUsername(String username) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return UserMapper.INSTANCE.toResponse(user);
    }

    public UserResponse getUserById(Long id) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return UserMapper.INSTANCE.toResponse(user);
    }
}
