package org.example.repository;

import org.example.models.Cart;
import org.example.models.CartItem;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository {
    Optional<CartItem> findById(Long id);
    List<CartItem> findByCart(Cart cart);
    CartItem save(CartItem cartItem);
    void delete(CartItem cartItem);
}
