package com.e_commerce.shopping.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.e_commerce.shopping.DTO.ProductDTO;
import com.e_commerce.shopping.Entity.ProductEntity;
import com.e_commerce.shopping.Exception.ResourceNotFoundException;
import com.e_commerce.shopping.Repository.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private ProductEntity productEntity;

    @BeforeEach
    void setUp() {
        productEntity = new ProductEntity();
        productEntity.setId(1L);
        productEntity.setName("Laptop");
        productEntity.setCategory("Electronics");
        productEntity.setPrice(BigDecimal.valueOf(1000.00));
    }

    @Test
    void shouldReturnAllProducts() {
        List<ProductEntity> productList = new ArrayList<>();
        productList.add(productEntity);

        when(productRepository.findAll()).thenReturn(productList);

        List<ProductDTO> result = productService.getAllProducts();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());
    }

    @Test
    void shouldReturnProductByIdWhenFound() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(productEntity));

        ProductDTO result = productService.getProductById(1L);

        assertNotNull(result);
        assertEquals("Laptop", result.getName());
        assertEquals("Electronics", result.getCategory());
    }

    @Test
    void shouldThrowExceptionWhenProductByIdNotFound() {
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> productService.getProductById(1L));
    }

    @Test
    void shouldReturnProductsByKeywordWhenFound() {
        List<ProductEntity> productList = new ArrayList<>();
        productList.add(productEntity);

        when(productRepository.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase("Laptop", "Laptop"))
                .thenReturn(productList);

        List<ProductDTO> result = productService.searchProducts("Laptop");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());
    }

    @Test
    void shouldReturnEmptyListWhenNoProductsFoundByKeyword() {
        when(productRepository.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase("Phone", "Phone"))
                .thenReturn(new ArrayList<>());

        List<ProductDTO> result = productService.searchProducts("Phone");

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}
