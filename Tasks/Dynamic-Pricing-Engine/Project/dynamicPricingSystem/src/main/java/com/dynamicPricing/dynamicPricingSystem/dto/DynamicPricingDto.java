package com.dynamicPricing.dynamicPricingSystem.dto;

import java.time.LocalDateTime;

public class DynamicPricingDto {
	
	private Long id;

    private Long productId;

    private Long finalPrice;

    private LocalDateTime calculatedAt;

    public DynamicPricingDto() {
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public Long getFinalPrice() {
		return finalPrice;
	}

	public void setFinalPrice(Long finalPrice) {
		this.finalPrice = finalPrice;
	}

	public LocalDateTime getCalculatedAt() {
		return calculatedAt;
	}

	public void setCalculatedAt(LocalDateTime calculatedAt) {
		this.calculatedAt = calculatedAt;
	}
    
    
}
