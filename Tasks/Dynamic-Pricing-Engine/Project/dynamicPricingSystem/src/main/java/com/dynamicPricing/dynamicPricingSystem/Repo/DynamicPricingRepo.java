package com.dynamicPricing.dynamicPricingSystem.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dynamicPricing.dynamicPricingSystem.Entity.DynamicPrice;

@Repository
public interface DynamicPricingRepo extends JpaRepository<DynamicPrice, Long> {

}