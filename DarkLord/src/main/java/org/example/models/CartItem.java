package org.example.models;

public class CartItem {
    private Long id;
    private Book book;
    private int quantity;
    private Cart cart;

    public CartItem() {}
    public CartItem(Long id, Book book, int quantity, Cart cart) {
        this.id = id;
        this.book = book;
        this.quantity = quantity;
        this.cart = cart;
    }

    public Long getId() { return id; }
    public Book getBook() { return book; }
    public int getQuantity() { return quantity; }
    public Cart getCart() { return cart; }

    public void setId(Long id) { this.id = id; }
    public void setBook(Book book) { this.book = book; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setCart(Cart cart) { this.cart = cart; }
}
