package org.example.repository;

import org.example.models.Book;

import java.util.Optional;

public interface BookRepository {
    Optional<Book> findById(Long id);
    Book save(Book book);
}