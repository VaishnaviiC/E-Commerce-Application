package com.e_commerce.shopping.DTO;

import java.math.BigDecimal;

import com.e_commerce.shopping.Entity.ProductEntity;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    
    private Long id;

    @NotBlank(message = "Product name is required")
    private String name;
    
    private String category;

    private String description;

    @Positive(message = "Price must be a positive value")
    @Digits(integer = 10, fraction = 2, message = "Price must have up to 2 decimal places")
    private BigDecimal price;

    private String imageUrl;

    public ProductDTO(ProductEntity entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.description = entity.getDescription();
        this.price = entity.getPrice();
        this.imageUrl = entity.getImageUrl();
        this.category = entity.getCategory();
    }
    
}
