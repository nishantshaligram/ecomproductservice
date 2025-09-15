package com.nishantshaligram.ecomproductservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequestDto {
    private String title;
    private String description;
    private String image;
    private String Category;
    private double price;
}
