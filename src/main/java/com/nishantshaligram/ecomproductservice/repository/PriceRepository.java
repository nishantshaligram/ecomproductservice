package com.nishantshaligram.ecomproductservice.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nishantshaligram.ecomproductservice.model.Price;

public interface PriceRepository extends JpaRepository<UUID, Price> {

}
