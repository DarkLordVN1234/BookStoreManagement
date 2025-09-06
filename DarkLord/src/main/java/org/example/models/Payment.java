package org.example.models;

import org.example.common.enums.PaymentMethod;
import org.example.common.enums.PaymentStatus;

public class Payment {
    private Long id;
    private Order order;
    private PaymentMethod method; // An enum for payment methods, e.g., CREDIT_CARD, PAYPAL
    private double amount;
    private PaymentStatus status; // An enum for payment status, e.g., PENDING, PAID, FAILED

    public Payment() {}
    public Payment(Long id, Order order, PaymentMethod method, double amount, PaymentStatus status) {
        this.id = id;
        this.order = order;
        this.method = method;
        this.amount = amount;
        this.status = status;
    }

    public Long getId() { return id; }
    public Order getOrder() { return order; }
    public PaymentMethod getMethod() { return method; }
    public double getAmount() { return amount; }
    public PaymentStatus getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setOrder(Order order) { this.order = order; }
    public void setMethod(PaymentMethod method) { this.method = method; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setStatus(PaymentStatus status) { this.status = status; }
}
