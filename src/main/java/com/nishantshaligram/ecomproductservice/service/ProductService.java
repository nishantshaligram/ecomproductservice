package com.nishantshaligram.ecomproductservice.service;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.nishantshaligram.ecomproductservice.dto.ProductCreateRequestDto;
import com.nishantshaligram.ecomproductservice.dto.ProductUpdateRequestDto;
import com.nishantshaligram.ecomproductservice.dto.ProductResponseDto;

public interface ProductService {
    public ProductResponseDto createProduct(ProductCreateRequestDto productCreateRequestDto);
    public ProductResponseDto getProduct( @PathVariable("id") UUID id );
    public ProductResponseDto updateProduct( @PathVariable("id") UUID id, ProductUpdateRequestDto productUpdateRequestDto );
    public void deleteProduct(@PathVariable("id") UUID id);
    public List<ProductResponseDto> getAllProducts( @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size );
}
