package com.nishantshaligram.ecomproductservice.dto;

import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryResponseDto {
    private UUID id;
    private String categoryName;
}
