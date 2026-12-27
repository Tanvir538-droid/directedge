package com.directedge.directedge.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.directedge.directedge.model.User;
import com.directedge.directedge.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;

    public AuthService(UserRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    public User register(User user) {
        if (repository.existsByUsername(user.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already taken");
        }
        String role = user.getRole() == null ? "" : user.getRole().toUpperCase();
        if (!role.equals("FARMER") && !role.equals("BUYER")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Role must be FARMER or BUYER");
        }
        user.setRole(role);
        user.setPassword(encoder.encode(user.getPassword()));
        return repository.save(user);
    }
}