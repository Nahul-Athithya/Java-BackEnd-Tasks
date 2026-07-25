package com.dynamicPricing.dynamicPricingSystem.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dynamicPricing.dynamicPricingSystem.Entity.PricingRule;

@Repository
public interface PricingRuleRepo extends JpaRepository<PricingRule, Long> {

}
