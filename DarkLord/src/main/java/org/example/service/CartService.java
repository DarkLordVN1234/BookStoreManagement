package org.example.service;

import org.example.models.Book;
import org.example.models.Cart;
import org.example.models.CartItem;
import org.example.models.User;
import org.example.repository.BookRepository;
import org.example.repository.CartRepository;

import java.util.Optional;

public class CartService {
    private final CartRepository cartRepository;
    private final BookRepository bookRepository;

    public CartService(CartRepository cartRepository, BookRepository bookRepository) {
        this.cartRepository = cartRepository;
        this.bookRepository = bookRepository;
    }

    public Cart addProductToCart(User user, Book book, int quantity) {
        Cart cart = cartRepository.findByUser(user).orElse(new Cart());
        cart.setUser(user);

        Optional<Book> foundBook = bookRepository.findById(book.getId());
        Book currentBook = foundBook.get();

        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getBook().getId().equals(currentBook.getId()))
                .findFirst();
        if (existingItem.isPresent()) {
            CartItem cartItem = existingItem.get();
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
        }
        else
        {
            CartItem newItem = new CartItem();
            newItem.setBook(currentBook);
            newItem.setQuantity(quantity);
            newItem.setCart(cart);
            cart.getItems().add(newItem);
        }
        return cartRepository.save(cart);
    }
}