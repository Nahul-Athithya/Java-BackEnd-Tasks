package com.dynamicPricing.dynamicPricingSystem.Services;


import com.dynamicPricing.dynamicPricingSystem.dto.DynamicPricingDto;

public interface PricingCalculationService {

    DynamicPricingDto calculatePrice(Long productId);

}