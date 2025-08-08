package com.e_commerce.shopping.DTO;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import com.e_commerce.shopping.Entity.CartEntity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartDTO {
    private Long cartId;
    private Long userId; 
    private BigDecimal totalPrice;
    private List<CartItemsDTO> items;

    public CartDTO(CartEntity cart) {
        this.cartId = cart.getId();
        this.userId = cart.getUser().getId();; 
        this.totalPrice = cart.getTotalPrice();
        this.items = cart.getCartItems().stream()
                .map(CartItemsDTO::new)
                .collect(Collectors.toList());
    }
}
