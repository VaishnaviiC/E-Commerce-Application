package com.e_commerce.shopping.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.e_commerce.shopping.DTO.ProductDTO;
import com.e_commerce.shopping.service.ProductService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/products")
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@GetMapping
	public ResponseEntity<List<ProductDTO>> getAllProducts(){
		log.info("API called: Get all products");
		
		return ResponseEntity.ok(productService.getAllProducts());
	}
	
	@GetMapping("/{productId}")
	public ResponseEntity<ProductDTO> getProductById(@PathVariable Long productId){
		log.info("API called: Get products by ID: {}", productId);
		
		return ResponseEntity.ok(productService.getProductById(productId));
	}
	
	@GetMapping("/search")
	public ResponseEntity<List<ProductDTO>> searchProduct(@RequestParam String keyword){
        log.info("API called: Search products with keyword: {}", keyword);

        return ResponseEntity.ok(productService.searchProducts(keyword));
	}
}
