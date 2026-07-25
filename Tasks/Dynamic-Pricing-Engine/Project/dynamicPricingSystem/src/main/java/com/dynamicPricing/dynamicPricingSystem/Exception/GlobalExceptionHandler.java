package com.dynamicPricing.dynamicPricingSystem.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dynamicPricing.dynamicPricingSystem.apiResponse.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse<Void>> handdleResourceNotFoundException(ResourceNotFoundException exception){
		
		ApiResponse<Void> exceptionResponse = 
				new ApiResponse<Void>(false, exception.getMessage(), null);
		
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.body(exceptionResponse);
	}
}
