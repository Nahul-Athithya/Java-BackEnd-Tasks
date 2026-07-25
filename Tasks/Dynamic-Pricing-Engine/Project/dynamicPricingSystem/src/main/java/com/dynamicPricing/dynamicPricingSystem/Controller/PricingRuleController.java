package com.dynamicPricing.dynamicPricingSystem.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dynamicPricing.dynamicPricingSystem.Services.PricingRuleServices;
import com.dynamicPricing.dynamicPricingSystem.apiResponse.ApiResponse;
import com.dynamicPricing.dynamicPricingSystem.dto.PricingRuleDto;

import jakarta.validation.Valid;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/pricing-rule")
public class PricingRuleController {

    private final PricingRuleServices pricingRuleService;

    public PricingRuleController(PricingRuleServices pricingRuleService) {
        this.pricingRuleService = pricingRuleService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PricingRuleDto>> createPricingRule(
            @Valid @RequestBody PricingRuleDto request) {

        PricingRuleDto responseDto =
                pricingRuleService.createPricingRule(request);

        ApiResponse<PricingRuleDto> response =
                new ApiResponse<>(
                        true,
                        "Pricing Rule created successfully",
                        responseDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PricingRuleDto>>> getAllPricingRules() {

        List<PricingRuleDto> rules =
                pricingRuleService.getAllPricingRules();

        ApiResponse<List<PricingRuleDto>> response =
                new ApiResponse<>(
                        true,
                        "List of Pricing Rules",
                        rules);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PricingRuleDto>> getPricingRuleById(
            @PathVariable Long id) {

        PricingRuleDto rule =
                pricingRuleService.getPricingRuleById(id);

        ApiResponse<PricingRuleDto> response =
                new ApiResponse<>(
                        true,
                        "Pricing Rule retrieved successfully",
                        rule);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PricingRuleDto>> updatePricingRule(
            @PathVariable Long id,
            @Valid @RequestBody PricingRuleDto request) {

        PricingRuleDto updatedRule =
                pricingRuleService.updatePricingRule(id, request);

        ApiResponse<PricingRuleDto> response =
                new ApiResponse<>(
                        true,
                        "Pricing Rule updated successfully",
                        updatedRule);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePricingRule(
            @PathVariable Long id) {

        pricingRuleService.deletePricingRule(id);

        ApiResponse<Void> response =
                new ApiResponse<>(
                        true,
                        "Pricing Rule deleted successfully",
                        null);

        return ResponseEntity.ok(response);
    }

}