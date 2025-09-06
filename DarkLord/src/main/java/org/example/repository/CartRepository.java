package org.example.repository;

// CartRepository.java
import org.example.models.Cart;
import org.example.models.User;

import java.util.Optional;

public interface CartRepository {
    Optional<Cart> findByUser(User user);
    Cart save(Cart cart);
    Optional<Cart> findById(Long id);
}