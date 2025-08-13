package com.example.springbootjwt.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.springbootjwt.dto.RegisterRequest;
import com.example.springbootjwt.entity.User;
import com.example.springbootjwt.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public ResponseEntity<?> registerUser(RegisterRequest registerRequest) {
        
        if (userRepository.existsByPhoneNumber(registerRequest.getPhoneNumber())) {
            return ResponseEntity.badRequest().body("Error: Phone number is already taken!");
        }

        
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            return ResponseEntity.badRequest().body("Error: Email is already taken!");
        }

        // Create new user's account
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setEmail(registerRequest.getEmail());
        user.setPhoneNumber(registerRequest.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));

        userRepository.save(user);

        String successMessage = String.format("%s with phone number %s and email %s registered Successfully.",
                user.getUsername(), user.getPhoneNumber(), user.getEmail());

        return ResponseEntity.ok(successMessage);
    }

//    public Optional<User> findUserByEmail(String email) {
//        return userRepository.findByEmail(email);
//    }

    public Optional<User> findUserByIdentifier(String identifier) {
        return userRepository.findByPhoneNumberOrEmail(identifier, identifier);
    }
}
