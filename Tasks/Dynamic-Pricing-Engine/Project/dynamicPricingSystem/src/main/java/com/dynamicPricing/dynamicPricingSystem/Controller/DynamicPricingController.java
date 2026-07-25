package com.dynamicPricing.dynamicPricingSystem.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dynamicPricing.dynamicPricingSystem.Services.PricingCalculationService;
import com.dynamicPricing.dynamicPricingSystem.apiResponse.ApiResponse;
import com.dynamicPricing.dynamicPricingSystem.dto.DynamicPricingDto;

@RestController
@RequestMapping("/api/pricing")
@CrossOrigin("*")
public class DynamicPricingController {

    private final PricingCalculationService pricingCalculationService;

    public DynamicPricingController(
            PricingCalculationService pricingCalculationService) {

        this.pricingCalculationService = pricingCalculationService;
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse<DynamicPricingDto>> calculatePrice(@PathVariable Long productId) {

        DynamicPricingDto response = pricingCalculationService.calculatePrice(productId);

        ApiResponse<DynamicPricingDto> apiResponse = new ApiResponse<>(true, "Price calculated successfully", response);

        return ResponseEntity.ok(apiResponse);
    }

}