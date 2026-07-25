package com.dynamicPricing.dynamicPricingSystem.Strategy;

import java.time.LocalTime;

import org.springframework.stereotype.Component;

import com.dynamicPricing.dynamicPricingSystem.Entity.PricingRule;
import com.dynamicPricing.dynamicPricingSystem.Entity.Products;
import com.dynamicPricing.dynamicPricingSystem.Enum.PricingRuleType;

@Component
public class TimePricingStrategy implements PricingStrategy {

    @Override
    public boolean supports(PricingRuleType type) {
        return type == PricingRuleType.TIME;
    }

    @Override
    public Long calculatePrice(Long currentPrice,
                               Products product,
                               PricingRule pricingRule) {

        String condition = pricingRule.getRuleCondition();

        String[] timeRange = condition.split("-");

        LocalTime start = LocalTime.parse(timeRange[0]);
        LocalTime end = LocalTime.parse(timeRange[1]);

        LocalTime now = LocalTime.now();

        if (now.isAfter(start) && now.isBefore(end)) {

            double adjustment = pricingRule.getAdjustmentValue();

            return currentPrice + Math.round(currentPrice * adjustment / 100);
        }

        return currentPrice;
    }

}