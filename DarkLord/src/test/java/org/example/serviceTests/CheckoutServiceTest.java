package org.example.serviceTests;

import org.example.common.exception.BookNotFoundException;
import org.example.common.exception.InsufficientStockException;
import org.example.models.Book;
import org.example.models.Cart;
import org.example.models.CartItem;
import org.example.models.Order;
import org.example.models.User;
import org.example.repository.BookRepository;
import org.example.service.CheckoutService;
import org.example.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Arrays;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class CheckoutServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private OrderService orderService;

    @InjectMocks
    private CheckoutService checkoutService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testProcessCheckout_successful() {
        // Arrange
        User user = new User();
        Book book = new Book();
        book.setId(1L);
        book.setStockQuantity(10);

        Cart cart = new Cart();
        cart.setUser(user);
        CartItem item = new CartItem();
        item.setBook(book);
        item.setQuantity(5);
        cart.getItems().add(item);

        Order mockOrder = new Order();
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(orderService.checkout(any(Order.class))).thenReturn(mockOrder);

        // Act
        Order finalOrder = checkoutService.processCheckout(cart);

        // Assert
        assertNotNull(finalOrder);
        verify(bookRepository, times(1)).save(book);
        assertEquals(5, book.getStockQuantity());
        verify(orderService, times(1)).checkout(any(Order.class));
    }

    @Test
    void testProcessCheckout_bookNotFound_throwsException() {
        // Arrange
        User user = new User();
        Book missingBook = new Book();
        missingBook.setId(99L);

        Cart cart = new Cart();
        cart.setUser(user);
        CartItem missingItem = new CartItem();
        missingItem.setBook(missingBook);
        missingItem.setQuantity(1);
        cart.setItems(Arrays.asList(missingItem));

        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(BookNotFoundException.class, () -> checkoutService.processCheckout(cart));

        verify(bookRepository, never()).save(any(Book.class));
        verify(orderService, never()).checkout(any(Order.class));
    }

    @Test
    void testProcessCheckout_partialStock_adjustsQuantity() {
        // Arrange
        User user = new User();
        Book book = new Book();
        book.setId(1L);
        book.setStockQuantity(5);

        Cart cart = new Cart();
        cart.setUser(user);
        CartItem item = new CartItem();
        item.setBook(book);
        item.setQuantity(10);
        cart.getItems().add(item);

        Order mockOrder = new Order();
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(orderService.checkout(any(Order.class))).thenAnswer(invocation -> {
            Order orderArg = invocation.getArgument(0);
            assertEquals(1, orderArg.getItems().size());
            assertEquals(5, orderArg.getItems().get(0).getQuantity());
            return mockOrder;
        });

        // Act
        Order finalOrder = checkoutService.processCheckout(cart);

        // Assert
        assertNotNull(finalOrder);
        verify(bookRepository, times(1)).save(book);
        assertEquals(0, book.getStockQuantity());
        verify(orderService, times(1)).checkout(any(Order.class));
    }

    @Test
    void testProcessCheckout_zeroStock_removesItemAndThrowsException() {
        // Arrange
        User user = new User();
        Book book = new Book();
        book.setId(1L);
        book.setStockQuantity(0);

        Cart cart = new Cart();
        cart.setUser(user);
        CartItem item = new CartItem();
        item.setBook(book);
        item.setQuantity(5);
        cart.getItems().add(item);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        // Act & Assert
        assertThrows(InsufficientStockException.class, () -> checkoutService.processCheckout(cart));

        verify(bookRepository, never()).save(any(Book.class));
        verify(orderService, never()).checkout(any(Order.class));
    }
}