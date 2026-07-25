package com.dynamicPricing.dynamicPricingSystem.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dynamicPricing.dynamicPricingSystem.Entity.Products;

@Repository
public interface ProductRepo extends JpaRepository<Products, Long>{

}
