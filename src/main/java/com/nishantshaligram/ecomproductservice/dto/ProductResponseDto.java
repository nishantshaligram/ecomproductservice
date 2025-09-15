package com.nishantshaligram.ecomproductservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponseDto {
    private String id;
    private String title;
    private String description;
    private String image;
    private String Category;
    private double price;
}
