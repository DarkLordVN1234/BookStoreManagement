package org.example.models;

import java.util.List;

public class Order {
    private Long id;
    private List<CartItem> items;
    private Payment payment;

    public Order() {}
    public Order(Long id, List<CartItem> items, Payment payment) {
        this.id = id;
        this.items = items;
        this.payment = payment;
    }

    public Long getId() { return id; }
    public List<CartItem> getItems() { return items; }
    public Payment getPayment() { return payment; }

    public void setId(Long id) { this.id = id; }
    public void setItems(List<CartItem> items) { this.items = items; }
    public void setPayment(Payment payment) { this.payment = payment; }
}