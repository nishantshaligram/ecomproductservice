package com.nishantshaligram.ecomproductservice.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nishantshaligram.ecomproductservice.model.Category;

@Repository
public interface CategoryRespository extends JpaRepository<Category, UUID> {

}
