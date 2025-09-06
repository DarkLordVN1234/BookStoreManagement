package org.example.models;

import java.util.List;

public class Category {
    private Long id;
    private String name;
    private String description;
    private List<Book> books;

    public Category() {}
    public Category(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public List<Book> getBooks() { return books; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setBooks(List<Book> books) { this.books = books; }
}