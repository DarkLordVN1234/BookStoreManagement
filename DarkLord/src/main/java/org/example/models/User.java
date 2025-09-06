package org.example.models;

import org.example.common.enums.UserRole;

import java.util.List;

public class User {
    private Long id;
    private String username;
    private String password;
    private String email;
    private String fullName;
    private String address;
    private String phone;
    private UserRole role; // An enum for user roles, e.g., CUSTOMER, ADMIN
    private Cart cart;
    private List<Review> reviews;

    public User() {}
    public User(Long id, String username, String password, String email, String fullName, String address, String phone, UserRole role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
        this.address = address;
        this.phone = phone;
        this.role = role;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public String getFullName() { return fullName; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public UserRole getRole() { return role; }
    public Cart getCart() { return cart; }
    public List<Review> getReviews() { return reviews; }

    public void setId(Long id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setEmail(String email) { this.email = email; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setRole(UserRole role) { this.role = role; }
    public void setCart(Cart cart) { this.cart = cart; }
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }
}