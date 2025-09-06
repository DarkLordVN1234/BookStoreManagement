package org.example.serviceTests;

import org.example.models.Book;
import org.example.models.Cart;
import org.example.models.CartItem;
import org.example.models.User;
import org.example.repository.BookRepository;
import org.example.repository.CartRepository;
import org.example.service.CartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private CartService cartService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddProductToNewCart() {
        // Arrange
        User user = new User();
        Book book = new Book();
        book.setId(1L);
        book.setStockQuantity(10);
        int quantityToAdd = 3;

        when(cartRepository.findByUser(user)).thenReturn(Optional.empty());
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(cartRepository.save(any(Cart.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Cart updatedCart = cartService.addProductToCart(user, book, quantityToAdd);

        // Assert
        assertNotNull(updatedCart);
        assertEquals(1, updatedCart.getItems().size());
        assertEquals(quantityToAdd, updatedCart.getItems().get(0).getQuantity());
        verify(cartRepository, times(1)).save(any(Cart.class));
    }

    @Test
    void testAddProductToExistingCart() {
        // Arrange
        User user = new User();
        Cart existingCart = new Cart();
        existingCart.setUser(user);
        Book book = new Book();
        book.setId(1L);
        book.setStockQuantity(10);
        CartItem existingItem = new CartItem();
        existingItem.setBook(book);
        existingItem.setQuantity(2);
        existingCart.getItems().add(existingItem);

        int quantityToAdd = 3;

        when(cartRepository.findByUser(user)).thenReturn(Optional.of(existingCart));
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(cartRepository.save(any(Cart.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Cart updatedCart = cartService.addProductToCart(user, book, quantityToAdd);

        // Assert
        assertNotNull(updatedCart);
        assertEquals(1, updatedCart.getItems().size());
        assertEquals(5, updatedCart.getItems().get(0).getQuantity());
        verify(cartRepository, times(1)).save(any(Cart.class));
    }
}