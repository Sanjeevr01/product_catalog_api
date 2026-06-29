package com.example.product_catalog_api.controller;

import com.example.product_catalog_api.dto.ApiResponseDto;
import com.example.product_catalog_api.dto.ProductRequestDto;
import com.example.product_catalog_api.dto.ProductResponseDto;
import com.example.product_catalog_api.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value = "/v1/products", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // CRUD: Create
    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<ProductResponseDto> createProduct(@Valid @RequestBody ProductRequestDto requestDto) {
        return new ResponseEntity<>(productService.createProduct(requestDto), HttpStatus.CREATED);
    }

    // CRUD: Read One
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    // CRUD: Read All (Handles Pagination /products?page=1&size=10&sort=price,asc)
    @GetMapping
    public ResponseEntity<Page<ProductResponseDto>> getAllProducts(Pageable pageable) {
        return ResponseEntity.ok(productService.getAllProducts(pageable));
    }

    // Requirement: /products/search?name=
    @GetMapping("/search")
    public ResponseEntity<Page<ProductResponseDto>> searchProductsByName(@RequestParam String name, Pageable pageable) {
        return ResponseEntity.ok(productService.searchProductsByName(name, pageable));
    }

    // Requirement: /products/category/{name}
    @GetMapping("/category/{name}")
    public ResponseEntity<Page<ProductResponseDto>> getProductsByCategory(@PathVariable String name, Pageable pageable) {
        return ResponseEntity.ok(productService.getProductsByCategory(name, pageable));
    }

    // CRUD: Update
    @PutMapping(value = "/{id}", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDto requestDto) {
        return ResponseEntity.ok(productService.updateProduct(id, requestDto));
    }

    // CRUD: Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok(new ApiResponseDto(true, "Product deleted successfully"));
    }

    // Requirement: Upload product images
    @PostMapping("/{id}/image")
    public ResponseEntity<ApiResponseDto> uploadImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        String path = productService.uploadProductImage(id, file);
        return ResponseEntity.ok(new ApiResponseDto(true, "Image uploaded successfully at: " + path));
    }

    // Requirement: Download product catalog CSV
    @GetMapping("/download/csv")
    public ResponseEntity<Resource> downloadCatalogCsv() {
        InputStreamResource file = new InputStreamResource(productService.downloadCatalogCsv());
        String fileName = "product_catalog.csv";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName)
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(file);
    }
}