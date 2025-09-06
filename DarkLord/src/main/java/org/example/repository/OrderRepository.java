package org.example.repository;

// OrderRepository.java
import org.example.models.Order;

import java.util.Optional;

public interface OrderRepository {
    Optional<Order> findById(Long id);
    Order save(Order order);
}