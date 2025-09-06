package org.example.models;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private Long id;
    private User user;
    private List<CartItem> items;

    public Cart() {
        this.items = new ArrayList<>();
    }
    public Cart(Long id, User user) {
        this.id = id;
        this.user = user;
        this.items = new ArrayList<>();
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public List<CartItem> getItems() { return items; }

    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setItems(List<CartItem> items) { this.items = items; }
}