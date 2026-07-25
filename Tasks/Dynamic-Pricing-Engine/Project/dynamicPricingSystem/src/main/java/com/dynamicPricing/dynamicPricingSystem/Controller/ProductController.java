package com.dynamicPricing.dynamicPricingSystem.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dynamicPricing.dynamicPricingSystem.Services.ProductServices;
import com.dynamicPricing.dynamicPricingSystem.apiResponse.ApiResponse;
import com.dynamicPricing.dynamicPricingSystem.dto.ProductDto;

import jakarta.validation.Valid;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/product")
public class ProductController {

	private final ProductServices productService;

    public ProductController(ProductServices productService) {
        this.productService = productService;
    }
	
	@PostMapping
	public ResponseEntity<ApiResponse<ProductDto>> createProduct(@Valid @RequestBody ProductDto request){
		
		ProductDto responseDto = productService.createProduct(request);
		
		ApiResponse<ProductDto> response = new ApiResponse<ProductDto>(true, "Product created sucessfully", responseDto);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping
	public ResponseEntity<ApiResponse<List<ProductDto>>> getAllProducts(){
		
		List<ProductDto> lsitOfProduct = productService.getAllProducts();
		
		ApiResponse<List<ProductDto>> responseList = new ApiResponse<List<ProductDto>>(true, "List of Products", lsitOfProduct);
		
		return ResponseEntity.ok(responseList);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<ProductDto>> getProductById(@PathVariable("id") Long id){
		
		ProductDto product = productService.getProductById(id);
		
		ApiResponse<ProductDto> responseProduct = new ApiResponse<ProductDto>(true, product);
		
		return ResponseEntity.ok(responseProduct);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<ProductDto>> updateProduct(@PathVariable("id") Long id, @Valid @RequestBody ProductDto request) {

	    ProductDto updatedProduct = productService.updateProduct(id, request);

	    ApiResponse<ProductDto> response = new ApiResponse<>(true, "Product updated successfully", updatedProduct);

	    return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteProduct( @PathVariable("id") Long id) {

	    productService.deleteProduct(id);

	    ApiResponse<Void> response = new ApiResponse<>(true,"Product deleted successfully", null);

	    return ResponseEntity.ok(response);
	}
	
}
