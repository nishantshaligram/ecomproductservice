package com.nishantshaligram.ecomproductservice.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nishantshaligram.ecomproductservice.dto.CategoryRequestDto;
import com.nishantshaligram.ecomproductservice.dto.CategoryResponseDto;

public interface CategoryService {
    public CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto);
    public CategoryResponseDto getCategory(UUID id);
    public CategoryResponseDto updateCategory(UUID id, CategoryRequestDto categoryRequestDto);
    public void deleteCategory(UUID id);
    public Page<CategoryResponseDto> getAllCategories(Pageable pageable);
}
