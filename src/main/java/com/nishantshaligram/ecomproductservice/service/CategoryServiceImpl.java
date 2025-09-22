package com.nishantshaligram.ecomproductservice.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.nishantshaligram.ecomproductservice.dto.CategoryRequestDto;
import com.nishantshaligram.ecomproductservice.dto.CategoryResponseDto;
import com.nishantshaligram.ecomproductservice.exception.CategoryNotFoundException;
import com.nishantshaligram.ecomproductservice.mapper.CategoryMapper;
import com.nishantshaligram.ecomproductservice.model.Category;
import com.nishantshaligram.ecomproductservice.repository.CategoryRespository;

@Service("categoryService")
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRespository categoryRespository;

    public CategoryServiceImpl(CategoryRespository categoryRespository) {
        this.categoryRespository = categoryRespository;
    }

    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto) {
        Category category = CategoryMapper.CategoryRequestDtoToCategory(categoryRequestDto);
        Category categoryCreated = categoryRespository.save(category);
        CategoryResponseDto categoryResponseDto = CategoryMapper.CategoryToCategoryResponseDto(categoryCreated);
        return categoryResponseDto;
    }

    @Override
    public CategoryResponseDto getCategory(UUID id) {
        Optional<Category> categoryOptional = categoryRespository.findById(id);
        if( ! categoryOptional.isPresent() ){
            throw new CategoryNotFoundException("Category not found!");
        }
        Category category = categoryOptional.get();
        CategoryResponseDto categoryResponseDto = CategoryMapper.CategoryToCategoryResponseDto(category);
        return categoryResponseDto;
    }

    @Override
    public CategoryResponseDto updateCategory(UUID id, CategoryRequestDto categoryRequestDto) {
        Optional<Category> categoryOptional = categoryRespository.findById(id);
        if( ! categoryOptional.isPresent() ){
            throw new CategoryNotFoundException("Category not found!");
        }
        Category category = categoryOptional.get();
        Category categoryChanges = CategoryMapper.CategoryRequestDtoToCategory(categoryRequestDto);
        categoryChanges.setId(category.getId());
        Category categoryUpdated = categoryRespository.save(categoryChanges);
        CategoryResponseDto categoryResponseDto = CategoryMapper.CategoryToCategoryResponseDto(categoryUpdated);
        return categoryResponseDto;
    }

    @Override
    public void deleteCategory(UUID id) {
        Optional<Category> categoryOptional = categoryRespository.findById(id);
        if( ! categoryOptional.isPresent() ){
            throw new CategoryNotFoundException("Category not found!");
        }
        Category category = categoryOptional.get();
        categoryRespository.delete(category);
        return;
    }

    @Override
    public Page<CategoryResponseDto> getAllCategories(Pageable pageable) {
        Page<Category> categories = categoryRespository.findAll(pageable);
        return categories.map( ( category ) -> CategoryMapper.CategoryToCategoryResponseDto(category) );
    }

}
