package com.nishantshaligram.ecomproductservice.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.PathVariable;

import com.nishantshaligram.ecomproductservice.dto.ProductCreateRequestDto;
import com.nishantshaligram.ecomproductservice.dto.ProductUpdateRequestDto;
import com.nishantshaligram.ecomproductservice.dto.ProductResponseDto;

public interface ProductService {
    public ProductResponseDto createProduct(ProductCreateRequestDto productCreateRequestDto);
    public ProductResponseDto getProduct(UUID id);
    public ProductResponseDto updateProduct(UUID id, ProductUpdateRequestDto productUpdateRequestDto);
    public void deleteProduct(UUID id);
    public Page<ProductResponseDto> getAllProducts(Pageable pageable);
}
