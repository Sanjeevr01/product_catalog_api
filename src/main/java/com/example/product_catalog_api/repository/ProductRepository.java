package com.example.product_catalog_api.repository;

import com.example.product_catalog_api.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Requirement: /products/search?name=
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);

    // Requirement: /products/category/{name}
    Page<Product> findByCategoryNameIgnoreCase(String categoryName, Pageable pageable);
}