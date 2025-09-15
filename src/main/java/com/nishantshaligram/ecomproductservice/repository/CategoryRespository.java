package com.nishantshaligram.ecomproductservice.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nishantshaligram.ecomproductservice.model.Category;

public interface CategoryRespository extends JpaRepository<UUID, Category> {

}
