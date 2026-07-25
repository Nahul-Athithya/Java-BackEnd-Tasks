package com.dynamicPricing.dynamicPricingSystem.Services;

import java.util.List;

import com.dynamicPricing.dynamicPricingSystem.dto.PricingRuleDto;

public interface PricingRuleServices {

    PricingRuleDto createPricingRule(PricingRuleDto request);

    List<PricingRuleDto> getAllPricingRules();

    PricingRuleDto getPricingRuleById(Long id);

    PricingRuleDto updatePricingRule(Long id, PricingRuleDto request);

    void deletePricingRule(Long id);

}