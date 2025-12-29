package com.example.dms.service;

import com.example.dms.persistence.entity.UserEntity;
import com.example.dms.persistence.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserEntity registerUser(
            String username,
            String email,
            String passwordHash
    ) {
        validateUniqueness(username, email);

        UUID userId = UUID.randomUUID();
        String s3Prefix = username + "-" + userId;

        UserEntity user = new UserEntity(
                userId,
                username,
                email,
                passwordHash,
                s3Prefix
        );

        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public UserEntity getUserById(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    private void validateUniqueness(String username, String email) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new IllegalStateException("Username already exists");
        }

        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalStateException("Email already exists");
        }
    }
}