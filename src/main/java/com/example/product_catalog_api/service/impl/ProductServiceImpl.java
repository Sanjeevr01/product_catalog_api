package com.example.product_catalog_api.service.impl;

import com.example.product_catalog_api.config.CatalogProperties;
import com.example.product_catalog_api.dto.ProductRequestDto;
import com.example.product_catalog_api.dto.ProductResponseDto;
import com.example.product_catalog_api.entity.Category;
import com.example.product_catalog_api.entity.Product;
import com.example.product_catalog_api.exception.ResourceNotFoundException;
import com.example.product_catalog_api.repository.CategoryRepository;
import com.example.product_catalog_api.repository.ProductRepository;
import com.example.product_catalog_api.service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository; // We'll build this next
    private final ModelMapper modelMapper;
    private final CatalogProperties catalogProperties;

    @Override
    public ProductResponseDto createProduct(ProductRequestDto dto) {
        // 1. Fetch the category safely from the database first
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + dto.getCategoryId()));

        // 2. Map the DTO fields to the Entity (Strict matching won't touch 'id' now)
        Product product = modelMapper.map(dto, Product.class);

        // Explicitly clear the ID to guarantee it's treated as a new insert
        product.setId(null);
        product.setCategory(category);

        // 3. Save and return
        Product savedProduct = productRepository.save(product);
        return modelMapper.map(savedProduct, ProductResponseDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with ID: " + id));
        return modelMapper.map(product, ProductResponseDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(product -> modelMapper.map(product, ProductResponseDto.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> searchProductsByName(String name, Pageable pageable) {
        return productRepository.findByNameContainingIgnoreCase(name, pageable)
                .map(product -> modelMapper.map(product, ProductResponseDto.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> getProductsByCategory(String categoryName, Pageable pageable) {
        return productRepository.findByCategoryNameIgnoreCase(categoryName, pageable)
                .map(product -> modelMapper.map(product, ProductResponseDto.class));
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto requestDto) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with ID: " + id));

        Category category = categoryRepository.findById(requestDto.getCategoryId())
                .orElseThrow(() -> new EntityNotFoundException("Category not found with ID: " + requestDto.getCategoryId()));

        modelMapper.map(requestDto, existingProduct);
        existingProduct.setCategory(category);

        Product updatedProduct = productRepository.save(existingProduct);
        return modelMapper.map(updatedProduct, ProductResponseDto.class);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new EntityNotFoundException("Product not found with ID: " + id);
        }
        productRepository.deleteById(id);
    }

    @Override
    public String uploadProductImage(Long id, MultipartFile file) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with ID: " + id));

        try {
            String uploadDir = catalogProperties.getImagePath();
            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            product.setImageUrl(filePath.toString());
            productRepository.save(product);

            return filePath.toString();
        } catch (Exception e) {
            throw new RuntimeException("Could not store image file. Error: " + e.getMessage());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public ByteArrayInputStream downloadCatalogCsv() {
        List<Product> products = productRepository.findAll();

        try (ByteArrayOutputStream out = new ByteArrayOutputStream();
             PrintWriter writer = new PrintWriter(out)) {

            // CSV Headers
            writer.println("ID,Name,Description,Price,Quantity,Category");

            for (Product p : products) {
                writer.println(String.format("%d,%s,%s,%s,%d,%s",
                        p.getId(),
                        p.getName(),
                        p.getDescription(),
                        p.getPrice().toString(),
                        p.getQuantity(),
                        p.getCategory() != null ? p.getCategory().getName() : "None"
                ));
            }
            writer.flush();
            return new ByteArrayInputStream(out.toByteArray());
        } catch (Exception e) {
            throw new RuntimeException("Failed to export product catalog to CSV: " + e.getMessage());
        }
    }
}