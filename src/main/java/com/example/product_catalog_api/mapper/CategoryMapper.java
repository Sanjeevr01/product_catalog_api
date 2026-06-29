package com.example.product_catalog_api.mapper;

import com.example.product_catalog_api.dto.CategoryDto;
import com.example.product_catalog_api.entity.Category;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CategoryMapper {

    private final ModelMapper modelMapper;

    // Convert DTO -> DB Entity
    public Category toEntity(CategoryDto dto) {
        return modelMapper.map(dto, Category.class);
    }

    // Convert DB Entity -> DTO
    public CategoryDto toDto(Category category) {
        return modelMapper.map(category, CategoryDto.class);
    }
}