package com.dynamicPricing.dynamicPricingSystem.Services;

import java.util.List;
import java.util.stream.Collectors;


import org.springframework.stereotype.Service;

import com.dynamicPricing.dynamicPricingSystem.Entity.Products;
import com.dynamicPricing.dynamicPricingSystem.Exception.ResourceNotFoundException;
import com.dynamicPricing.dynamicPricingSystem.Repo.ProductRepo;
import com.dynamicPricing.dynamicPricingSystem.dto.ProductDto;
import com.dynamicPricing.dynamicPricingSystem.mapper.ProductMapper;

@Service
public class ProductServiceImplementation implements ProductServices{
	
	
	private final ProductRepo productRepo;
	private final ProductMapper mapper;
	
	public ProductServiceImplementation(ProductRepo productRepo,ProductMapper mapper) {
		this.productRepo = productRepo;
		this.mapper = mapper;
	}

	@Override
	public ProductDto createProduct(ProductDto request) {
		
		Products newProduct = mapper.mapToNewProduct(request);
		Products createdProduct = productRepo.save(newProduct);
		
		return mapper.mapToDto(createdProduct);
	}

	@Override
	public List<ProductDto> getAllProducts() {
		
		List<Products> listOfProducts = productRepo.findAll();
		
		return listOfProducts.stream()
				.map(mapper :: mapToDto)
				.collect(Collectors.toList());
	}

	@Override
	public ProductDto getProductById(Long id) {
		
		Products product = productRepo.findById(id)
		        .orElseThrow(() ->
		                new ResourceNotFoundException("Product not found with id: " + id));
		
		return mapper.mapToDto(product);
	}
	
	@Override
	public ProductDto updateProduct(Long id, ProductDto request) {

	    Products existingProduct = productRepo.findById(id)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Product not found with id: " + id));

	    existingProduct.setName(request.getName());
	    existingProduct.setBasePrice(request.getBasePrice());
	    existingProduct.setStock(request.getStock());

	    Products updatedProduct = productRepo.save(existingProduct);

	    return mapper.mapToDto(updatedProduct);
	}
	
	@Override
	public void deleteProduct(Long id) {

	    Products existingProduct = productRepo.findById(id)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Product not found with id: " + id));

	    productRepo.delete(existingProduct);
	}
	
	
}
