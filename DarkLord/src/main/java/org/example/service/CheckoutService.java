package org.example.service;

import org.example.common.exception.BookNotFoundException;
import org.example.common.exception.InsufficientStockException;
import org.example.models.Book;
import org.example.models.Cart;
import org.example.models.CartItem;
import org.example.models.Order;
import org.example.models.Payment;
import org.example.repository.BookRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CheckoutService {
    private final BookRepository bookRepository;
    private final OrderService orderService;

    public CheckoutService(BookRepository bookRepository, OrderService orderService) {
        this.bookRepository = bookRepository;
        this.orderService = orderService;
    }

    public Order processCheckout(Cart cart) {
        List<CartItem> processedItems = new ArrayList<>();

        for (CartItem item : cart.getItems()) {
            Optional<Book> optionalBook = bookRepository.findById(item.getBook().getId());
            if (!optionalBook.isPresent()) {
                throw new BookNotFoundException("Book with ID " + item.getBook().getId() + " not found.");
            }

            Book foundBook = optionalBook.get();
            int requestedQuantity = item.getQuantity();
            int availableStock = foundBook.getStockQuantity();

            if (availableStock > 0) {
                int finalQuantity = Math.min(requestedQuantity, availableStock);

                if (availableStock < requestedQuantity) foundBook.setStockQuantity(0);
                else foundBook.setStockQuantity(availableStock - finalQuantity);
                bookRepository.save(foundBook);

                CartItem newItem = new CartItem();
                newItem.setBook(foundBook);
                newItem.setQuantity(finalQuantity);
                processedItems.add(newItem);
            }
        }

        if (processedItems.isEmpty()) {
            throw new InsufficientStockException("Cannot create an order with no available items.");
        }

        Order newOrder = new Order();
        newOrder.setItems(processedItems);
        newOrder.setPayment(new Payment());

        return orderService.checkout(newOrder);
    }
}