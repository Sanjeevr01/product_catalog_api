package com.example.product_catalog_api.service;

import com.example.product_catalog_api.dto.ProductRequestDto;
import com.example.product_catalog_api.dto.ProductResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;

public interface ProductService {
    ProductResponseDto createProduct(ProductRequestDto requestDto);
    ProductResponseDto getProductById(Long id);
    Page<ProductResponseDto> getAllProducts(Pageable pageable);
    Page<ProductResponseDto> searchProductsByName(String name, Pageable pageable);
    Page<ProductResponseDto> getProductsByCategory(String categoryName, Pageable pageable);
    ProductResponseDto updateProduct(Long id, ProductRequestDto requestDto);
    void deleteProduct(Long id);

    // File upload/download requirements
    String uploadProductImage(Long id, MultipartFile file);
    ByteArrayInputStream downloadCatalogCsv();
}