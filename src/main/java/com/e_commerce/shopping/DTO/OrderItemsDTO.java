package com.e_commerce.shopping.DTO;

import java.math.BigDecimal;

import com.e_commerce.shopping.Entity.OrderItemsEntity;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemsDTO {

    private Long productId;
    
    private String productName;
    
    @NotBlank(message = "Mention quantity")
    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;

    @NotBlank(message = "Price at purchase is required")
    @Positive(message = "Price at purchase must be positive")
    private BigDecimal priceAtPurchase;
    
    public OrderItemsDTO(OrderItemsEntity orderItem) {
        this.productId = orderItem.getProduct().getId();
        this.productName = orderItem.getProduct().getName();
        this.quantity = orderItem.getQuantity();
        this.priceAtPurchase = orderItem.getPriceAtPurchase();
    }
}
