package com.nishantshaligram.ecomproductservice.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nishantshaligram.ecomproductservice.dto.ProductRequestDto;
import com.nishantshaligram.ecomproductservice.dto.ProductResponseDto;

public interface ProductService {
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto);
    public ProductResponseDto getProduct(UUID id);
    public ProductResponseDto updateProduct(UUID id, ProductRequestDto productRequestDto);
    public void deleteProduct(UUID id);
    public Page<ProductResponseDto> getAllProducts(Pageable pageable);
}
