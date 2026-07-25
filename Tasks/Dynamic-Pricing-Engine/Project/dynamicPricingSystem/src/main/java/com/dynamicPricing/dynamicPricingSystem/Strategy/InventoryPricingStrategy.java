package com.dynamicPricing.dynamicPricingSystem.Strategy;

import org.springframework.stereotype.Component;

import com.dynamicPricing.dynamicPricingSystem.Entity.PricingRule;
import com.dynamicPricing.dynamicPricingSystem.Entity.Products;
import com.dynamicPricing.dynamicPricingSystem.Enum.PricingRuleType;

@Component
public class InventoryPricingStrategy implements PricingStrategy {

    @Override
    public boolean supports(PricingRuleType type) {
        return type == PricingRuleType.INVENTORY;
    }

    @Override
    public Long calculatePrice(Long currentPrice,
                               Products product,
                               PricingRule pricingRule) {

        String condition = pricingRule.getRuleCondition();
        double adjustment = pricingRule.getAdjustmentValue();

        if (condition.contains("<")) {

            String[] parts = condition.split("<");

            if (parts.length < 2) {
                return currentPrice;
            }

            int threshold = Integer.parseInt(parts[1].trim());

            if (product.getStock() < threshold) {
                return currentPrice +
                        Math.round(currentPrice * adjustment / 100);
            }

        } else if (condition.contains(">")) {

            String[] parts = condition.split(">");

            if (parts.length < 2) {
                return currentPrice;
            }

            int threshold = Integer.parseInt(parts[1].trim());

            // High inventory → discount
            if (product.getStock() > threshold) {
                return currentPrice -
                        Math.round(currentPrice * adjustment / 100);
            }

        }

        return currentPrice;
    }
}