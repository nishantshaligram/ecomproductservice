package com.nishantshaligram.ecomproductservice.dto;

import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponseDto {
    private UUID id;
    private String title;
    private String description;
    private String image;
    private UUID Category;
    private UUID price;
}
