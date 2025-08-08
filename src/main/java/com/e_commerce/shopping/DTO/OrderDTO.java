package com.e_commerce.shopping.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.e_commerce.shopping.Entity.OrderEntity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
	
	private Long id;
	
    @NotBlank(message = "UserId is required")
    private Long userId;
    
    private LocalDateTime orderDate;
    
    @NotBlank(message = "Order status is required")
    private String orderStatus;
    
    @NotBlank(message="Total amount is required")
    @Positive(message = "Total amount must be positive")
    private BigDecimal totalAmount;
    
    private List<OrderItemsDTO> orderItems;

    public OrderDTO(OrderEntity order) {
        this.id = order.getId();
        this.userId = order.getUser().getId();
        this.orderDate = order.getOrderDate();
        this.orderStatus = order.getOrderStatus();
        this.totalAmount = order.getTotalAmount();
        this.orderItems = order.getOrderItems().stream()
                .map(OrderItemsDTO::new)
                .collect(Collectors.toList());
    }
}
