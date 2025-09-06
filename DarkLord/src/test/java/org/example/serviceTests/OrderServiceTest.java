package org.example.serviceTests;

import org.example.common.enums.PaymentStatus;
import org.example.models.Book;
import org.example.models.CartItem;
import org.example.models.Order;
import org.example.models.Payment;
import org.example.repository.BookRepository;
import org.example.repository.OrderRepository;
import org.example.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCheckout_successful() {
        // Arrange
        Book book = new Book();
        book.setId(1L);
        book.setStockQuantity(50);

        CartItem item = new CartItem();
        item.setBook(book);
        item.setQuantity(5);

        Payment payment = new Payment();
        payment.setStatus(PaymentStatus.PENDING);
        Order order = new Order();
        order.setItems(Arrays.asList(item));
        order.setPayment(payment);

        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Order processedOrder = orderService.checkout(order);

        // Assert
        assertEquals(PaymentStatus.PAID, processedOrder.getPayment().getStatus());
        assertEquals(45, book.getStockQuantity());
        verify(bookRepository, times(1)).save(book);
        verify(orderRepository, times(1)).save(order);
    }

    @Test
    void testCancelOrder_restoresStock() {
        // Arrange
        Book book = new Book();
        book.setId(1L);
        book.setStockQuantity(45);

        CartItem item = new CartItem();
        item.setBook(book);
        item.setQuantity(5);

        Payment payment = new Payment();
        payment.setStatus(PaymentStatus.PAID);
        Order order = new Order();
        order.setItems(Arrays.asList(item));
        order.setPayment(payment);

        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Order canceledOrder = orderService.cancelOrder(order);

        // Assert
        assertEquals(PaymentStatus.CANCELED, canceledOrder.getPayment().getStatus());
        assertEquals(50, book.getStockQuantity());
        verify(bookRepository, times(1)).save(book);
        verify(orderRepository, times(1)).save(order);
    }
}