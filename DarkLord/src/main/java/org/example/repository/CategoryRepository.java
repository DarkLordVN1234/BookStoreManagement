package org.example.repository;

import org.example.models.Category;

import java.util.Optional;

public interface CategoryRepository {
    Optional<Category> findById(Long id);
    Optional<Category> findByName(String name);
    Category save(Category category);
}