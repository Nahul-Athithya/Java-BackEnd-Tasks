package com.dynamicPricing.dynamicPricingSystem.mapper;

import org.springframework.stereotype.Component;

import com.dynamicPricing.dynamicPricingSystem.Entity.Products;
import com.dynamicPricing.dynamicPricingSystem.dto.ProductDto;

@Component
public class ProductMapper {
	
	public Products mapToNewProduct(ProductDto productDto) { 
		
		if(productDto == null) {
			return null;
		}
		
		Products product = new Products();
		
		product.setName(productDto.getName());
		product.setBasePrice(productDto.getBasePrice());
		product.setStock(productDto.getStock());
		
		return product;
	}
	
	public ProductDto mapToDto(Products product) {
		
		if(product == null) {
			return null;
		}
		
		ProductDto dto = new ProductDto();
		
		dto.setId(product.getId());
		dto.setName(product.getName());
		dto.setBasePrice(product.getBasePrice());
		dto.setStock(product.getStock());
		
		return dto;
	}
	
	
}
