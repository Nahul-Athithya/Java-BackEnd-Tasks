package com.dynamicPricing.dynamicPricingSystem.mapper;

import org.springframework.stereotype.Component;

import com.dynamicPricing.dynamicPricingSystem.Entity.PricingRule;
import com.dynamicPricing.dynamicPricingSystem.dto.PricingRuleDto;

@Component
public class PricingRuleMapper {

    public PricingRule mapToEntity(PricingRuleDto dto) {

        if (dto == null) {
            return null;
        }

        PricingRule rule = new PricingRule();

        rule.setRuleName(dto.getRuleName());
        rule.setType(dto.getType());
        rule.setRuleCondition(dto.getRuleCondition());
        rule.setAdjustmentValue(dto.getAdjustmentValue());
        rule.setPriority(dto.getPriority());
        rule.setActive(dto.getActive());

        return rule;
    }

    public PricingRuleDto mapToDto(PricingRule rule) {

        if (rule == null) {
            return null;
        }

        PricingRuleDto dto = new PricingRuleDto();

        dto.setId(rule.getId());
        dto.setRuleName(rule.getRuleName());
        dto.setType(rule.getType());
        dto.setRuleCondition(rule.getRuleCondition());
        dto.setAdjustmentValue(rule.getAdjustmentValue());
        dto.setPriority(rule.getPriority());
        dto.setActive(rule.getActive());

        return dto;
    }
}