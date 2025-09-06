package org.example.repository;

import org.example.models.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(Long id);
    User save(User user);
    // You could add other methods here as needed, e.g., findByUsername
}