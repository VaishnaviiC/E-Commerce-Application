package com.e_commerce.shopping.DTO;

import java.math.BigDecimal;

import com.e_commerce.shopping.Entity.CartItemsEntity;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemsDTO {
    private Long productId;

    private String productName;
    
    @Min(value = 1, message = "Quantity must be at least 1")
    @Max(value = 5, message = "Quantity cannot exceed 5")
    private int quantity;
    private BigDecimal totalPrice;

    public CartItemsDTO(CartItemsEntity item) {
        this.productId = item.getProduct().getId();
        this.productName = item.getProduct().getName();
        this.quantity = item.getQuantity();
        this.totalPrice = item.getTotalPrice();
    }
}