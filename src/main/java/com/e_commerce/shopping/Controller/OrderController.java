package com.e_commerce.shopping.Controller;

import com.e_commerce.shopping.DTO.OrderDTO;
import com.e_commerce.shopping.service.OrderService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderDTO> placeOrder(@RequestParam Long userId) {
        log.info("Received request to place an order for userId: {}", userId);
        try {
            return ResponseEntity.ok(orderService.placeOrder(userId));
        } catch (Exception e) {
            log.error("Error placing order for userId: {}. Error: {}", userId, e.getMessage(), e);
            throw e; 
        }
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<List<OrderDTO>> getOrderHistory(@PathVariable Long userId) {
        log.info("Received request to fetch order history for userId: {}", userId);
        try {
            return ResponseEntity.ok(orderService.getOrderHistory(userId));
        } catch (Exception e) {
            log.error("Error fetching order history for userId: {}. Error: {}", userId, e.getMessage(), e);
            throw e; 
        }
    }
    
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long orderId, @RequestParam Long userId) {
        log.info("Received request to fetch order details for orderId: {} by userId: {}", orderId, userId);
        try {
        	return ResponseEntity.ok(orderService.getOrderById(orderId, userId));
        } catch (Exception e) {
            log.error("Error fetching order details for orderId: {} by userId: {}. Error: {}", orderId, userId, e.getMessage(), e);
            throw e; 
        }
    }
}
