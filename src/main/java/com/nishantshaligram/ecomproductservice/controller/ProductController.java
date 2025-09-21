package com.nishantshaligram.ecomproductservice.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nishantshaligram.ecomproductservice.dto.ProductCreateRequestDto;
import com.nishantshaligram.ecomproductservice.dto.ProductResponseDto;
import com.nishantshaligram.ecomproductservice.dto.ProductUpdateRequestDto;
import com.nishantshaligram.ecomproductservice.service.ProductServiceImpl;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/v1/products")
public class ProductController {

    public ProductServiceImpl productServiceImpl;

    public ProductController( ProductServiceImpl productServiceImpl) {
        this.productServiceImpl = productServiceImpl;
    }

    @PostMapping("/")
    public ResponseEntity<ProductResponseDto> createProduct(ProductCreateRequestDto product) {
        ProductResponseDto productResponseDto = productServiceImpl.createProduct(product);
        return ResponseEntity.ok(productResponseDto);
    }

    @PostMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProduct(@PathVariable("id") UUID id) {
        ProductResponseDto productResponseDto = productServiceImpl.getProduct(id);
        return ResponseEntity.ok(productResponseDto);
    }

    @PutMapping("/")
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable("id") UUID id,ProductUpdateRequestDto product) {
        ProductResponseDto productResponseDto = productServiceImpl.updateProduct(id, product);
        return ResponseEntity.ok(productResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProductResponseDto> deleteProduct(@PathVariable("id") UUID id) {
        productServiceImpl.deleteProduct(id);
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/")
    public ResponseEntity<Page<ProductResponseDto>> getAllProducts(Pageable pageable) {
        Page<ProductResponseDto> products = productServiceImpl.getAllProducts(pageable);
        return ResponseEntity.ok(products);
    }
    
}
