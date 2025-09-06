package org.example.service;

import org.example.common.enums.PaymentStatus;
import org.example.models.Book;
import org.example.models.CartItem;
import org.example.models.Order;
import org.example.repository.BookRepository;
import org.example.repository.OrderRepository;

public class OrderService {
    private final OrderRepository orderRepository;
    private final BookRepository bookRepository;

    public OrderService(OrderRepository orderRepository, BookRepository bookRepository) {
        this.orderRepository = orderRepository;
        this.bookRepository = bookRepository;
    }

    public Order checkout(Order order) {
        for (CartItem item : order.getItems()) {
            Book book = item.getBook();
            book.setStockQuantity(book.getStockQuantity() - item.getQuantity());
            bookRepository.save(book);
        }
        order.getPayment().setStatus(PaymentStatus.PAID);
        return orderRepository.save(order);
    }

    public Order cancelOrder(Order order) {
        for (CartItem item : order.getItems()) {
            Book book = item.getBook();
            book.setStockQuantity(book.getStockQuantity() + item.getQuantity());
            bookRepository.save(book);
        }
        order.getPayment().setStatus(PaymentStatus.CANCELED);
        return orderRepository.save(order);
    }
}