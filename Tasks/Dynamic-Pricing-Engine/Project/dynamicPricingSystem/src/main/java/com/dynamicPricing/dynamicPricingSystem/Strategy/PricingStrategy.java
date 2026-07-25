package com.dynamicPricing.dynamicPricingSystem.Strategy;

import com.dynamicPricing.dynamicPricingSystem.Entity.PricingRule;
import com.dynamicPricing.dynamicPricingSystem.Entity.Products;
import com.dynamicPricing.dynamicPricingSystem.Enum.PricingRuleType;

public interface PricingStrategy {
	 
    boolean supports(PricingRuleType type);
    
    Long calculatePrice(Long currentPrice,Products product,PricingRule pricingRule);
}
