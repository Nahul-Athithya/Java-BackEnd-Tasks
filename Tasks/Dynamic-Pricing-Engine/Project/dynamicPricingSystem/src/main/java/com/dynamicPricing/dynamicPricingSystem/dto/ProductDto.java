package com.dynamicPricing.dynamicPricingSystem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductDto {

	private Long id;
	
	@NotBlank(message = "Product name must be mentioned")
	private String name;
	
	@NotNull(message = "Product base price must be mentioned")
	@Min(1)
	private Long basePrice;
	
	@NotNull(message = "Product base stock must be mentioned")
	@Min(1)
    private Integer stock;

	
	


	public ProductDto() {
		super();
		// TODO Auto-generated constructor stub
	}


	public ProductDto(Long id, @NotBlank(message = "Product name must be mentioned") String name,
			@NotBlank(message = "Product base price must be mentioned") Long basePrice) {
		super();
		this.id = id;
		this.name = name;
		this.basePrice = basePrice;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Long getBasePrice() {
		return basePrice;
	}


	public void setBasePrice(Long basePrice) {
		this.basePrice = basePrice;
	}


	public Integer getStock() {
		return stock;
	}


	public void setStock(Integer stock) {
		this.stock = stock;
	}
	

}
