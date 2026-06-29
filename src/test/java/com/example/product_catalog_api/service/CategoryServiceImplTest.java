package com.example.product_catalog_api.service;

import com.example.product_catalog_api.dto.CategoryDto;
import com.example.product_catalog_api.entity.Category;
import com.example.product_catalog_api.repository.CategoryRepository;
import com.example.product_catalog_api.service.impl.CategoryServiceImpl;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceImplTest {

    @Mock
    private CategoryRepository categoryRepository;

    @Spy
    private ModelMapper modelMapper = new ModelMapper();

    @InjectMocks
    private CategoryServiceImpl categoryService;

    @Test
    public void testCreateCategory_ShouldSaveAndReturnCategoryDto_WhenNameIsUnique() {
        // Arrange
        CategoryDto inputDto = new CategoryDto(null, "Books", "Reading material");
        Category mockCategory = new Category(1L, "Books", "Reading material", null);

        Mockito.when(categoryRepository.findByNameIgnoreCase("Books")).thenReturn(Optional.empty());
        Mockito.when(categoryRepository.save(Mockito.any(Category.class))).thenReturn(mockCategory);

        // Act
        CategoryDto result = categoryService.createCategory(inputDto);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Books");
        Mockito.verify(categoryRepository, Mockito.times(1)).findByNameIgnoreCase("Books");
        Mockito.verify(categoryRepository, Mockito.times(1)).save(Mockito.any(Category.class));
    }

    @Test
    public void testCreateCategory_ShouldThrowIllegalArgumentException_WhenNameAlreadyExists() {
        // Arrange
        CategoryDto inputDto = new CategoryDto(null, "Books", "Reading material");
        Category duplicateCategory = new Category(1L, "Books", "Reading material", null);

        Mockito.when(categoryRepository.findByNameIgnoreCase("Books")).thenReturn(Optional.of(duplicateCategory));

        // Act & Assert
        assertThatThrownBy(() -> categoryService.createCategory(inputDto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Category with name 'Books' already exists.");

        Mockito.verify(categoryRepository, Mockito.never()).save(Mockito.any(Category.class));
    }

    @Test
    public void testGetCategoryById_ShouldReturnCategoryDto_WhenIdExists() {
        // Arrange
        Long categoryId = 1L;
        Category mockCategory = new Category(categoryId, "Electronics", "Devices", null);
        Mockito.when(categoryRepository.findById(categoryId)).thenReturn(Optional.of(mockCategory));

        // Act
        CategoryDto result = categoryService.getCategoryById(categoryId);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(categoryId);
        assertThat(result.getName()).isEqualTo("Electronics");
    }

    @Test
    public void testGetCategoryById_ShouldThrowEntityNotFoundException_WhenIdDoesNotExist() {
        // Arrange
        Long invalidId = 99L;
        Mockito.when(categoryRepository.findById(invalidId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> categoryService.getCategoryById(invalidId))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Category not found with ID: " + invalidId);
    }

    @Test
    public void testGetAllCategories_ShouldReturnListOfCategoryDtos() {
        // Arrange
        List<Category> mockCategories = Arrays.asList(
                new Category(1L, "Electronics", "Devices", null),
                new Category(2L, "Books", "Reading material", null)
        );
        Mockito.when(categoryRepository.findAll()).thenReturn(mockCategories);

        // Act
        List<CategoryDto> result = categoryService.getAllCategories();

        // Assert
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getName()).isEqualTo("Electronics");
        assertThat(result.get(1).getName()).isEqualTo("Books");
    }

    @Test
    public void testUpdateCategory_ShouldUpdateAndReturnCategoryDto_WhenIdExists() {
        // Arrange
        Long categoryId = 1L;
        Category existingCategory = new Category(categoryId, "Old Name", "Old Desc", null);
        CategoryDto updateDetails = new CategoryDto(null, "New Name", "New Desc");
        Category updatedCategory = new Category(categoryId, "New Name", "New Desc", null);

        Mockito.when(categoryRepository.findById(categoryId)).thenReturn(Optional.of(existingCategory));
        Mockito.when(categoryRepository.save(existingCategory)).thenReturn(updatedCategory);

        // Act
        CategoryDto result = categoryService.updateCategory(categoryId, updateDetails);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("New Name");
        assertThat(result.getDescription()).isEqualTo("New Desc");
    }

    @Test
    public void testDeleteCategory_ShouldDelete_WhenIdExists() {
        // Arrange
        Long categoryId = 1L;
        Mockito.when(categoryRepository.existsById(categoryId)).thenReturn(true);

        // Act
        categoryService.deleteCategory(categoryId);

        // Assert
        Mockito.verify(categoryRepository, Mockito.times(1)).deleteById(categoryId);
    }

    @Test
    public void testDeleteCategory_ShouldThrowEntityNotFoundException_WhenIdDoesNotExist() {
        // Arrange
        Long invalidId = 99L;
        Mockito.when(categoryRepository.existsById(invalidId)).thenReturn(false);

        // Act & Assert
        assertThatThrownBy(() -> categoryService.deleteCategory(invalidId))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Category not found with ID: " + invalidId);

        Mockito.verify(categoryRepository, Mockito.never()).deleteById(invalidId);
    }
}