package com.example.product_catalog_api.repository;

import com.example.product_catalog_api.entity.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class CategoryRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    public void testFindByNameIgnoreCase_ShouldReturnMatchingCategory() {
        // Arrange: Persist a category with mixed case to verify case-insensitivity
        Category testCategory = new Category(null, "Test_Books", "Reading materials", null);
        entityManager.persist(testCategory);
        entityManager.flush();

        // Act: Fire the repository finder method using a lowercase search string
        Optional<Category> foundCategory = categoryRepository.findByNameIgnoreCase("test_books");

        // Assert: Ensure the record is accurately fetched out
        assertThat(foundCategory).isPresent();
        assertThat(foundCategory.get().getName()).isEqualTo("Test_Books");
        assertThat(foundCategory.get().getDescription()).isEqualTo("Reading materials");
    }

    @Test
    public void testFindByNameIgnoreCase_ShouldReturnEmpty_WhenCategoryDoesNotExist() {
        // Act
        Optional<Category> foundCategory = categoryRepository.findByNameIgnoreCase("Non_Existent_Category");

        // Assert
        assertThat(foundCategory).isEmpty();
    }
}