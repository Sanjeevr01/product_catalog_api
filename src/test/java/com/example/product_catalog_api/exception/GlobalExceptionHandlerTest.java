package com.example.product_catalog_api.exception;

import com.example.product_catalog_api.controller.CategoryController;
import com.example.product_catalog_api.service.CategoryService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CategoryController.class)
public class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CategoryService categoryService;

    @Test
    public void handleResourceNotFound_ShouldReturn404AndErrorResponse() throws Exception {
        // Arrange: Mock the custom ResourceNotFoundException
        Mockito.when(categoryService.getCategoryById(88L))
                .thenThrow(new ResourceNotFoundException("Resource not found with ID: 88"));

        // Act & Assert
        mockMvc.perform(get("/v1/categories/88")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Resource not found with ID: 88"))
                .andExpect(jsonPath("$.statusCode").value(404))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    public void handleEntityNotFound_ShouldReturn404AndErrorResponse() throws Exception {
        // Arrange: Mock the standard JPA EntityNotFoundException
        Mockito.when(categoryService.getCategoryById(99L))
                .thenThrow(new EntityNotFoundException("Category not found with ID: 99"));

        // Act & Assert
        mockMvc.perform(get("/v1/categories/99")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Category not found with ID: 99"))
                .andExpect(jsonPath("$.statusCode").value(404))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    public void handleDuplicateProduct_ShouldReturn409ConflictAndErrorResponse() throws Exception {
        // Arrange: Mock the custom DuplicateProductException
        Mockito.when(categoryService.getCategoryById(77L))
                .thenThrow(new DuplicateProductException("Product name already exists"));

        // Act & Assert
        mockMvc.perform(get("/v1/categories/77")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Product name already exists"))
                .andExpect(jsonPath("$.statusCode").value(409))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    public void handleGlobalException_ShouldReturn500Fallback_WhenUnexpectedExceptionOccurs() throws Exception {
        // Arrange: Mock a general runtime exception to hit the fallback Exception.class handler
        Mockito.when(categoryService.getCategoryById(100L))
                .thenThrow(new RuntimeException("Database timeout exception"));

        // Act & Assert
        mockMvc.perform(get("/v1/categories/100")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("An unexpected internal error occurred: Database timeout exception"))
                .andExpect(jsonPath("$.statusCode").value(500))
                .andExpect(jsonPath("$.timestamp").exists());
    }
}