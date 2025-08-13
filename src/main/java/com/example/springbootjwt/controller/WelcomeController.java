package com.example.springbootjwt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootjwt.entity.User;
import com.example.springbootjwt.service.UserService;

@RestController
@RequestMapping("/api")
public class WelcomeController {

    @Autowired
    private UserService userService;

    @GetMapping("/welcome")
    public String welcome() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String usernameFromToken = userDetails.getUsername();

        User user = userService.findUserByIdentifier(usernameFromToken)
                .orElse(null);

        return "Welcome " + (user != null ? user.getUsername() : "User");
    }
}