package com.nishantshaligram.ecomproductservice.model;

import jakarta.persistence.Entity;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Price extends BaseModel {
    private Double amount;
    private String currency="USD";
}
