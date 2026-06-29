package com.example.product_catalog_api.mapper;

import com.example.product_catalog_api.dto.ProductRequestDto;
import com.example.product_catalog_api.dto.ProductResponseDto;
import com.example.product_catalog_api.entity.Product;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductMapper {

    private final ModelMapper modelMapper;

    // Convert Request DTO -> DB Entity
    public Product toEntity(ProductRequestDto dto) {
        return modelMapper.map(dto, Product.class);
    }

    // Convert DB Entity -> Response DTO
    public ProductResponseDto toResponseDto(Product product) {
        return modelMapper.map(product, ProductResponseDto.class);
    }

    // Update existing DB Entity with updated Request DTO fields
    public void updateEntityFromDto(ProductRequestDto dto, Product product) {
        modelMapper.map(dto, product);
    }
}