package org.example.repository;

import org.example.models.Book;
import org.example.models.Review;
import org.example.models.User;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository {
    Optional<Review> findById(Long id);
    List<Review> findByUser(User user);
    List<Review> findByBook(Book book);
    Review save(Review review);
    void delete(Review review);
}