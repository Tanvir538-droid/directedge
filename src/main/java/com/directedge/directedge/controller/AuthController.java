package com.directedge.directedge.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.directedge.directedge.model.User;
import com.directedge.directedge.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public Map<String, Object> register(@Valid @RequestBody User user) {
        User saved = service.register(user);
        return Map.of("id", saved.getId(), "username", saved.getUsername(), "role", saved.getRole());
    }
}