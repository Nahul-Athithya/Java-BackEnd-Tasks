package com.dynamicPricing.dynamicPricingSystem.mapper;

import org.springframework.stereotype.Component;

import com.dynamicPricing.dynamicPricingSystem.Entity.DynamicPrice;
import com.dynamicPricing.dynamicPricingSystem.Entity.Products;
import com.dynamicPricing.dynamicPricingSystem.dto.DynamicPricingDto;

@Component
public class DynamicPricingMapper {

    public DynamicPricingDto mapToDto(DynamicPrice price) {

        if (price == null) {
            return null;
        }

        DynamicPricingDto dto = new DynamicPricingDto();

        dto.setId(price.getId());
        dto.setProductId(price.getProduct().getId());
        dto.setFinalPrice(price.getFinalPrice());
        dto.setCalculatedAt(price.getCalculatedAt());

        return dto;
    }

    public DynamicPrice mapToEntity(DynamicPricingDto dto, Products product) {

        if (dto == null) {
            return null;
        }

        DynamicPrice price = new DynamicPrice();

        price.setProduct(product);
        price.setFinalPrice(dto.getFinalPrice());
        price.setCalculatedAt(dto.getCalculatedAt());

        return price;
    }

}