package org.example.repository;

import org.example.models.Order;
import org.example.models.Payment;

import java.util.Optional;

public interface PaymentRepository {
    Optional<Payment> findById(Long id);
    Optional<Payment> findByOrder(Order order);
    Payment save(Payment payment);
}