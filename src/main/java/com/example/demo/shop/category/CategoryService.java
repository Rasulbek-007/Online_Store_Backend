package com.example.demo.shop.category;

import com.example.demo.shop.category.dto.CategoryRequestDto;
import com.example.demo.shop.category.dto.CategoryResponseDto;
import com.example.demo.shop.category.dto.CategoryUpdateRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    Page<CategoryResponseDto> getAllCategory(CategoryFilterParams filterParams, Pageable pageable);

    CategoryEntity getCategory(Long id);

    CategoryResponseDto getById(Long id);

    CategoryResponseDto createCategory(CategoryRequestDto requestDto);

    CategoryResponseDto updateCategory(Long id, CategoryUpdateRequestDto updateRequestDto);

    void deleteCategory(Long id);
}
