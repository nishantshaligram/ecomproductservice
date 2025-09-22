package com.nishantshaligram.ecomproductservice.mapper;

import com.nishantshaligram.ecomproductservice.model.Category;
import com.nishantshaligram.ecomproductservice.model.Price;
import com.nishantshaligram.ecomproductservice.model.Product;
import com.nishantshaligram.ecomproductservice.repository.CategoryRespository;
import com.nishantshaligram.ecomproductservice.repository.PriceRepository;

import java.lang.foreign.Linker.Option;
import java.util.Optional;

import com.nishantshaligram.ecomproductservice.dto.ProductRequestDto;
import com.nishantshaligram.ecomproductservice.dto.ProductResponseDto;
import com.nishantshaligram.ecomproductservice.exception.CategoryNotFoundException;

public class ProductMapper {

    private static CategoryRespository categoryRespository;
    private static PriceRepository priceRepository;

    public static Product ProductRequestDtoToProduct( ProductRequestDto productRequestDto ){
        Product product = new Product();
        product.setTitle(productRequestDto.getTitle());
        product.setDescription(productRequestDto.getDescription());
        product.setImage(productRequestDto.getImage());

        Optional<Category> categoryOptional = categoryRespository.findById(productRequestDto.getCategory());
        if( ! categoryOptional.isPresent()){
            throw new CategoryNotFoundException("Category Not found");
        }
        Category category = categoryOptional.get();
        product.setCategory(category);

        Price price = new Price();
        price.setAmount(productRequestDto.getPrice());
        priceRepository.save(price);
        product.setPrice(price);
        
        return product;
    }

    public static ProductResponseDto ProductToProductResponseDto( Product product ){
        ProductResponseDto productResponseDto = new ProductResponseDto();
        if (product.getId() != null) {
            productResponseDto.setId(product.getId());
        }
        productResponseDto.setTitle(product.getTitle());
        productResponseDto.setDescription(product.getDescription());
        productResponseDto.setImage(product.getImage());
        if (product.getCategory() != null) {
            productResponseDto.setCategory(product.getCategory().getId());
        }
        if (product.getPrice() != null) {
            productResponseDto.setPrice(product.getPrice().getId());
        }
        return productResponseDto;
    }
}
