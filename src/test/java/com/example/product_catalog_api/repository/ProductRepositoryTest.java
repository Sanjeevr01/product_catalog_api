package com.example.product_catalog_api.repository;

import com.example.product_catalog_api.entity.Category;
import com.example.product_catalog_api.entity.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ProductRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ProductRepository productRepository;

    @Test
    public void testFindByNameContaining_ShouldReturnMatchingProducts() {
        // Changed name to "Test_Electronics" to avoid unique constraint collisions with real data
        Category electronics = new Category(null, "Test_Electronics", "Devices", null);
        entityManager.persist(electronics);

        // Changed name to "Test_iPhone 16 Pro"
        Product phone = Product.builder()
                .name("Test_iPhone 16 Pro")
                .description("Flagship Phone")
                .price(BigDecimal.valueOf(999.00))
                .quantity(10)
                .category(electronics)
                .build();

        entityManager.persist(phone);
        entityManager.flush();

        // Run your implementation method looking for the new unique test string
        Page<Product> productPage = productRepository.findByNameContainingIgnoreCase("Test_iPhone", PageRequest.of(0, 10));

        // Assert rules verify constraints match
        assertThat(productPage.getContent()).hasSize(1);
        assertThat(productPage.getContent().get(0).getName()).isEqualTo("Test_iPhone 16 Pro");
    }
}