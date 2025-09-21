package com.nishantshaligram.ecomproductservice.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.nishantshaligram.ecomproductservice.dto.ProductCreateRequestDto;
import com.nishantshaligram.ecomproductservice.dto.ProductResponseDto;
import com.nishantshaligram.ecomproductservice.dto.ProductUpdateRequestDto;
import com.nishantshaligram.ecomproductservice.exception.ProductNotFoundException;
import com.nishantshaligram.ecomproductservice.mapper.ProductMapper;
import com.nishantshaligram.ecomproductservice.model.Category;
import com.nishantshaligram.ecomproductservice.model.Product;
import com.nishantshaligram.ecomproductservice.repository.CategoryRespository;
import com.nishantshaligram.ecomproductservice.repository.PriceRepository;
import com.nishantshaligram.ecomproductservice.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;
    private final CategoryRespository categoryRespository;
    private final PriceRepository priceRepository;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRespository categoryRespository,
            PriceRepository priceRepository) {
        this.productRepository = productRepository;
        this.categoryRespository = categoryRespository;
        this.priceRepository = priceRepository;
    }

    @Override
    public ProductResponseDto createProduct(ProductCreateRequestDto productRequestDto) {
        Product product = ProductMapper.ProductCreateRequestDtoToProduct(productRequestDto);
        Product createdProduct = productRepository.save(product);
        ProductResponseDto productResponseDto = ProductMapper.ProductToProductResponseDto(createdProduct);
        return productResponseDto;
    }

    @Override
    public ProductResponseDto getProduct(UUID id) {
        Optional<Product> productOptional = productRepository.findById(id);
        if( ! productOptional.isPresent() ) {
            throw new ProductNotFoundException("Product not found.");
        }
        Product product = productOptional.get();
        ProductResponseDto productResponseDto = ProductMapper.ProductToProductResponseDto(product);
        return productResponseDto;
    }

    @Override
    public ProductResponseDto updateProduct(UUID id, ProductUpdateRequestDto productRequestDto) {
        Optional<Product> productOptional = productRepository.findById(id);
        if( ! productOptional.isPresent() ) {
            throw new ProductNotFoundException("Product not found.");
        }
        Product product = productOptional.get();
        Product productChanges = ProductMapper.ProductUpdateRequestDtoToProduct(product, productRequestDto);
        Product updatedProduct = productRepository.save(productChanges);
        
        ProductResponseDto productResponseDto = ProductMapper.ProductToProductResponseDto(updatedProduct);
        return productResponseDto;
    }

    @Override
    public void deleteProduct(UUID id) {
        Optional<Product> productOptional = productRepository.findById(id);
        if( ! productOptional.isPresent() ) {
            throw new ProductNotFoundException("Product not found.");
        }
        Product product = productOptional.get();
        productRepository.delete(product);
        return;
    }

    @Override
    public Page<ProductResponseDto> getAllProducts(Pageable pageable) {
        Page<Product> products = productRepository.findAll(pageable);
        return products.map(product -> ProductMapper.ProductToProductResponseDto(product));
    }

}
