package com.directedge.directedge.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.directedge.directedge.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsername(String username);
}