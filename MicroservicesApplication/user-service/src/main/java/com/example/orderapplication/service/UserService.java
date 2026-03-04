package com.example.orderapplication.service;

import com.example.orderapplication.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.orderapplication.entity.User;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public boolean validateUser(Long userId) {
        return userRepository
                .findById(userId)
                .map(User::isActive)
                .orElse(false);
    }
}


