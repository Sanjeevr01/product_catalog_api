package com.example.product_catalog_api.repository;

import com.example.product_catalog_api.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    // Helper to fetch category by name for endpoint mappings
    Optional<Category> findByNameIgnoreCase(String name);
}