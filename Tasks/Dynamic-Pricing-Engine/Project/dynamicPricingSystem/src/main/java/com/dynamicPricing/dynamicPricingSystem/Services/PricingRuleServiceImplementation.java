package com.dynamicPricing.dynamicPricingSystem.Services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.dynamicPricing.dynamicPricingSystem.Entity.PricingRule;
import com.dynamicPricing.dynamicPricingSystem.Exception.ResourceNotFoundException;
import com.dynamicPricing.dynamicPricingSystem.Repo.PricingRuleRepo;
import com.dynamicPricing.dynamicPricingSystem.dto.PricingRuleDto;
import com.dynamicPricing.dynamicPricingSystem.mapper.PricingRuleMapper;

@Service
public class PricingRuleServiceImplementation implements PricingRuleServices {

    private final PricingRuleRepo pricingRuleRepo;
    private final PricingRuleMapper mapper;

    public PricingRuleServiceImplementation(PricingRuleRepo pricingRuleRepo,
                                            PricingRuleMapper mapper) {
        this.pricingRuleRepo = pricingRuleRepo;
        this.mapper = mapper;
    }

    @Override
    public PricingRuleDto createPricingRule(PricingRuleDto request) {

        PricingRule pricingRule = mapper.mapToEntity(request);

        PricingRule createdRule = pricingRuleRepo.save(pricingRule);

        return mapper.mapToDto(createdRule);
    }

    @Override
    public List<PricingRuleDto> getAllPricingRules() {

        List<PricingRule> listOfRules = pricingRuleRepo.findAll();

        return listOfRules.stream()
                .map(mapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public PricingRuleDto getPricingRuleById(Long id) {

        PricingRule rule = getPricingRuleOrThrow(id);

        return mapper.mapToDto(rule);
    }

    @Override
    public PricingRuleDto updatePricingRule(Long id, PricingRuleDto request) {

        PricingRule existingRule = getPricingRuleOrThrow(id);

        existingRule.setRuleName(request.getRuleName());
        existingRule.setType(request.getType());
        existingRule.setRuleCondition(request.getRuleCondition());
        existingRule.setAdjustmentValue(request.getAdjustmentValue());
        existingRule.setPriority(request.getPriority());
        existingRule.setActive(request.getActive());

        PricingRule updatedRule = pricingRuleRepo.save(existingRule);

        return mapper.mapToDto(updatedRule);
    }

    @Override
    public void deletePricingRule(Long id) {

        PricingRule existingRule = getPricingRuleOrThrow(id);

        pricingRuleRepo.delete(existingRule);
    }

    private PricingRule getPricingRuleOrThrow(Long id) {

        return pricingRuleRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Pricing Rule not found with id : " + id));
    }

}