package com.nishantshaligram.ecomproductservice.mapper;

import com.nishantshaligram.ecomproductservice.model.Category;
import com.nishantshaligram.ecomproductservice.model.Price;
import com.nishantshaligram.ecomproductservice.model.Product;
import com.nishantshaligram.ecomproductservice.dto.ProductRequestDto;
import com.nishantshaligram.ecomproductservice.dto.ProductResponseDto;

public class ProductMapper {

    public static Product ProductRequestDtoToProduct( ProductRequestDto productRequestDto ){
        Category category = new Category();
        category.setCategoryName(productRequestDto.getCategory());

        Price price = new Price();
        price.setAmount(productRequestDto.getPrice());

        Product product = new Product();
        product.setTitle(productRequestDto.getTitle());
        product.setDescription(productRequestDto.getDescription());
        product.setImage(productRequestDto.getImage());
        product.setCategory(category);
        product.setPrice(price);
        return product;
    }

    public static ProductResponseDto ProductToProductResponseDto( Product product ){
        ProductResponseDto productResponseDto = new ProductResponseDto();
        productResponseDto.setId(product.getId().toString());
        productResponseDto.setTitle(product.getTitle());
        productResponseDto.setDescription(product.getDescription());
        productResponseDto.setImage(product.getImage());
        productResponseDto.setCategory(product.getCategory().getCategoryName());
        productResponseDto.setPrice(product.getPrice().getAmount());
        return productResponseDto;
    }
}
