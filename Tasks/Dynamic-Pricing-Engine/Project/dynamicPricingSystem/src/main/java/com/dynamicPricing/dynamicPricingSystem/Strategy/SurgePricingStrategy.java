package com.dynamicPricing.dynamicPricingSystem.Strategy;

import org.springframework.stereotype.Component;

import com.dynamicPricing.dynamicPricingSystem.Entity.PricingRule;
import com.dynamicPricing.dynamicPricingSystem.Entity.Products;
import com.dynamicPricing.dynamicPricingSystem.Enum.PricingRuleType;

@Component
public class SurgePricingStrategy implements PricingStrategy {

    @Override
    public boolean supports(PricingRuleType type) {
        return type == PricingRuleType.SURGE;
    }

    @Override
    public Long calculatePrice(Long currentPrice,
                               Products product,
                               PricingRule pricingRule) {

        double adjustment = pricingRule.getAdjustmentValue();

        return currentPrice + Math.round(currentPrice * adjustment / 100);
    }

}