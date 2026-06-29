package com.example.product_catalog_api.controller;

import com.example.product_catalog_api.entity.Category;
import com.example.product_catalog_api.repository.CategoryRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional // Automatically rolls back database changes after each test run
public class CategoryControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp() {
        // Clear old test data if needed, though @Transactional handles the rollback
        categoryRepository.deleteAll();
    }

    @Test
    public void testCreateCategory_ShouldReturnCreatedStatusAndPayload() throws Exception {
        // Arrange: Prepare unique payload map to simulate raw JSON request body
        Map<String, String> categoryRequest = new HashMap<>();
        categoryRequest.put("name", "Integration_Books");
        categoryRequest.put("description", "Novels, textbooks, and journals");

        // Act & Assert: Perform the live POST call and verify full stack behavior
        mockMvc.perform(post("/v1/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(categoryRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Integration_Books"))
                .andExpect(jsonPath("$.description").value("Novels, textbooks, and journals"));
    }

    @Test
    public void testGetAllCategories_ShouldReturnStoredCategories() throws Exception {
        // Arrange: Seed actual database entities
        Category clothing = new Category(null, "Integration_Clothing", "Apparel", null);
        categoryRepository.save(clothing);

        // Act & Assert: Verify that the complete framework fetches records cleanly
        mockMvc.perform(get("/v1/categories")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("Integration_Clothing"));
    }
}