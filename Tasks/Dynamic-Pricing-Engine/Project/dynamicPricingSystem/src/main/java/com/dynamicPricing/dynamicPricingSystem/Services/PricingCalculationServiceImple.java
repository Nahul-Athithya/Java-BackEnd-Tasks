package com.dynamicPricing.dynamicPricingSystem.Services;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.dynamicPricing.dynamicPricingSystem.Entity.DynamicPrice;
import com.dynamicPricing.dynamicPricingSystem.Entity.PricingRule;
import com.dynamicPricing.dynamicPricingSystem.Entity.Products;
import com.dynamicPricing.dynamicPricingSystem.Exception.ResourceNotFoundException;
import com.dynamicPricing.dynamicPricingSystem.Repo.DynamicPricingRepo;
import com.dynamicPricing.dynamicPricingSystem.Repo.PricingRuleRepo;
import com.dynamicPricing.dynamicPricingSystem.Repo.ProductRepo;
import com.dynamicPricing.dynamicPricingSystem.Strategy.PricingStrategy;
import com.dynamicPricing.dynamicPricingSystem.dto.DynamicPricingDto;
import com.dynamicPricing.dynamicPricingSystem.mapper.DynamicPricingMapper;

@Service
public class PricingCalculationServiceImple
        implements PricingCalculationService {

    private final ProductRepo productRepo;
    private final PricingRuleRepo pricingRuleRepo;
    private final DynamicPricingRepo dynamicPriceRepo;
    private final DynamicPricingMapper mapper;
    private final List<PricingStrategy> strategies;

    public PricingCalculationServiceImple(
            ProductRepo productRepo,
            PricingRuleRepo pricingRuleRepo,
            DynamicPricingRepo dynamicPriceRepo,
            DynamicPricingMapper mapper,
            List<PricingStrategy> strategies) {

        this.productRepo = productRepo;
        this.pricingRuleRepo = pricingRuleRepo;
        this.dynamicPriceRepo = dynamicPriceRepo;
        this.mapper = mapper;
        this.strategies = strategies;
    }

    @Override
    public DynamicPricingDto calculatePrice(Long productId) {

        Products product = productRepo.findById(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id : " + productId));

        Long finalPrice = product.getBasePrice();

        List<PricingRule> rules = pricingRuleRepo.findAll()
                .stream()
                .filter(PricingRule::getActive)
                .sorted(Comparator.comparing(PricingRule::getPriority))
                .toList();

        for (PricingRule rule : rules) {

            for (PricingStrategy strategy : strategies) {

                if (strategy.supports(rule.getType())) {

                    finalPrice = strategy.calculatePrice(
                            finalPrice,
                            product,
                            rule
                    );

                }
            }
        }

        DynamicPrice dynamicPrice = new DynamicPrice();

        dynamicPrice.setProduct(product);
        dynamicPrice.setFinalPrice(finalPrice);
        dynamicPrice.setCalculatedAt(LocalDateTime.now());

        DynamicPrice savedPrice = dynamicPriceRepo.save(dynamicPrice);

        return mapper.mapToDto(savedPrice);
    }

}