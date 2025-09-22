package com.nishantshaligram.ecomproductservice.mapper;

import com.nishantshaligram.ecomproductservice.dto.CategoryRequestDto;
import com.nishantshaligram.ecomproductservice.dto.CategoryResponseDto;
import com.nishantshaligram.ecomproductservice.model.Category;

public class CategoryMapper {

    public static Category CategoryRequestDtoToCategory( CategoryRequestDto categoryRequestDto ){
        Category category = new Category();
        category.setCategoryName(categoryRequestDto.getCategoryName());
        return category;
    }

    public static CategoryResponseDto CategoryToCategoryResponseDto( Category category ){
        CategoryResponseDto categoryResponseDto = new CategoryResponseDto();
        categoryResponseDto.setId(category.getId().toString());
        categoryResponseDto.setCategoryName(category.getCategoryName());
        return categoryResponseDto;
    }
}
