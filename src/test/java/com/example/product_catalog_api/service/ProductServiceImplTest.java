package com.example.product_catalog_api.service;

import com.example.product_catalog_api.dto.ProductResponseDto;
import com.example.product_catalog_api.entity.Category;
import com.example.product_catalog_api.entity.Product;
import com.example.product_catalog_api.repository.CategoryRepository;
import com.example.product_catalog_api.repository.ProductRepository;
import com.example.product_catalog_api.service.impl.ProductServiceImpl;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @Spy
    private ModelMapper modelMapper = new ModelMapper();

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    public void testGetAllProducts_ShouldReturnPaginatedProductDtos() {
        // Arrange
        Pageable pageable = PageRequest.of(0, 10);
        Category mockCategory = new Category(1L, "Electronics", "Devices", null);
        Product mockProduct = Product.builder()
                .id(1L)
                .name("iPhone 16 Pro")
                .description("Flagship")
                .price(BigDecimal.valueOf(999.00))
                .quantity(10)
                .category(mockCategory)
                .build();

        Page<Product> productPage = new PageImpl<>(Collections.singletonList(mockProduct));
        Mockito.when(productRepository.findAll(pageable)).thenReturn(productPage);

        // Act
        Page<ProductResponseDto> result = productService.getAllProducts(pageable);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getName()).isEqualTo("iPhone 16 Pro");
        assertThat(result.getContent().get(0).getCategory().getName()).isEqualTo("Electronics");

        Mockito.verify(productRepository, Mockito.times(1)).findAll(pageable);
    }

    @Test
    public void testGetProductById_ShouldThrowEntityNotFoundException_WhenProductDoesNotExist() {
        // Arrange
        Long invalidProductId = 99L;
        Mockito.when(productRepository.findById(invalidProductId)).thenReturn(Optional.empty());

        // Act & Assert (Aligned with your actual Service Implementation exception type)
        assertThatThrownBy(() -> productService.getProductById(invalidProductId))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Product not found with ID: " + invalidProductId);

        Mockito.verify(productRepository, Mockito.times(1)).findById(invalidProductId);
    }
}