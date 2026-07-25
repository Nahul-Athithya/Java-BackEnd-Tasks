package com.dynamicPricing.dynamicPricingSystem.Services;

import java.util.List;

import com.dynamicPricing.dynamicPricingSystem.dto.ProductDto;

public interface ProductServices {

    ProductDto createProduct(ProductDto request);

    List<ProductDto> getAllProducts();

    ProductDto getProductById(Long id);

    ProductDto updateProduct(Long id, ProductDto request);

    void deleteProduct(Long id);
}
