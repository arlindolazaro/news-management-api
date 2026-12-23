package com.arlindolazaro.newsmanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arlindolazaro.newsmanagement.domain.category.Category;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByName(String name);
    boolean existsByName(String name);
}