 package com.blogverse.backend.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.blogverse.backend.model.User;
import com.blogverse.backend.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Registration
    public String register(User user) {

        Optional<User> existingUser =
                userRepository.findByEmail(user.getEmail());

        if (existingUser.isPresent()) {
            return "Email already registered";
        }

        userRepository.save(user);

        return "Registration successful";
    }

    // Login
    public boolean login(String email, String password) {

        Optional<User> user =
                userRepository.findByEmail(email);

        if (user.isPresent()) {
            return user.get().getPassword().equals(password);
        }

        return false;
    }
}