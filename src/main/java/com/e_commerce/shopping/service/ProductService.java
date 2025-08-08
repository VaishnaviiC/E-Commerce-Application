package com.e_commerce.shopping.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.e_commerce.shopping.DTO.ProductDTO;
import com.e_commerce.shopping.Entity.ProductEntity;
import com.e_commerce.shopping.Exception.ResourceNotFoundException;
import com.e_commerce.shopping.Repository.ProductRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	public List<ProductDTO> getAllProducts() {
        log.info("Fetching all products");
		return productRepository.findAll()
				.stream()
	            .map(ProductDTO::new)
	            .collect(Collectors.toList());
	}
	
	public ProductDTO getProductById(Long productId) {
        log.info("Fetching product by ID: {}", productId);
        ProductEntity product = productRepository.findById(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: "+ productId));
	    return new ProductDTO(product);

	}
	
	public List<ProductDTO> searchProducts(String keyword) {
		log.info("Searching product with keyword: {}", keyword);

		return productRepository.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(keyword, keyword)
	            .stream()
	            .map(ProductDTO::new)
	            .collect(Collectors.toList());
		}
}
