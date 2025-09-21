package com.nishantshaligram.ecomproductservice.mapper;

import com.nishantshaligram.ecomproductservice.model.Category;
import com.nishantshaligram.ecomproductservice.model.Price;
import com.nishantshaligram.ecomproductservice.model.Product;
import com.nishantshaligram.ecomproductservice.dto.ProductCreateRequestDto;
import com.nishantshaligram.ecomproductservice.dto.ProductResponseDto;
import com.nishantshaligram.ecomproductservice.dto.ProductUpdateRequestDto;

public class ProductMapper {

    public static Product ProductCreateRequestDtoToProduct( ProductCreateRequestDto productRequestDto ){
        Product product = new Product();
        product.setTitle(productRequestDto.getTitle());
        product.setDescription(productRequestDto.getDescription());
        product.setImage(productRequestDto.getImage());

        Category category = new Category();
        category.setCategoryName(productRequestDto.getCategory());
        product.setCategory(category);

        Price price = new Price();
        price.setAmount(productRequestDto.getPrice());
        product.setPrice(price);
        
        return product;
    }

    public static Product ProductUpdateRequestDtoToProduct( Product product, ProductUpdateRequestDto productRequestDto ){
        if( ! productRequestDto.getTitle().isEmpty() ) {
            product.setTitle(productRequestDto.getTitle());
        }
        if( ! productRequestDto.getDescription().isEmpty() ){
            product.setDescription(productRequestDto.getDescription());
        }
        if( ! productRequestDto.getImage().isEmpty() ) {
            product.setImage(productRequestDto.getImage());
        }

        if( ! productRequestDto.getCategory().isEmpty() ) {
            Category category = new Category();
            category.setCategoryName(productRequestDto.getCategory());
            product.setCategory(category);
        }
        if( productRequestDto.getPrice() > 0.0 ) {
            Price price = new Price();
            price.setAmount(productRequestDto.getPrice());
            product.setPrice(price);
        }   

        return product;
    }

    public static ProductResponseDto ProductToProductResponseDto( Product product ){
        ProductResponseDto productResponseDto = new ProductResponseDto();
        if (product.getId() != null) {
            productResponseDto.setId(product.getId().toString());
        }
        productResponseDto.setTitle(product.getTitle());
        productResponseDto.setDescription(product.getDescription());
        productResponseDto.setImage(product.getImage());
        if (product.getCategory() != null) {
            productResponseDto.setCategory(product.getCategory().getCategoryName());
        }
        if (product.getPrice() != null) {
            productResponseDto.setPrice(product.getPrice().getAmount());
        }
        return productResponseDto;
    }
}
