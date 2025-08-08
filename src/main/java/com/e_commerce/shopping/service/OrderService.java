package com.e_commerce.shopping.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.e_commerce.shopping.DTO.OrderDTO;
import com.e_commerce.shopping.DTO.OrderItemsDTO;
import com.e_commerce.shopping.Entity.CartEntity;
import com.e_commerce.shopping.Entity.CartItemsEntity;
import com.e_commerce.shopping.Entity.OrderEntity;
import com.e_commerce.shopping.Entity.OrderItemsEntity;
import com.e_commerce.shopping.Entity.UserEntity;
import com.e_commerce.shopping.Exception.ResourceNotFoundException;
import com.e_commerce.shopping.Repository.CartRepository;
import com.e_commerce.shopping.Repository.OrderRepository;
import com.e_commerce.shopping.Repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository,
                        CartRepository cartRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public OrderDTO placeOrder(Long userId) {
        log.info("Attempting to place an order for userId: {}", userId);

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.error("User not found for userId: {}", userId);
                    return new ResourceNotFoundException("User not found");
                });

        CartEntity cart = cartRepository.findByUser(user)
                .orElseThrow(() -> {
                    log.error("Cart not found for userId: {}", userId);
                    return new ResourceNotFoundException("Cart not found for user");
                });

        List<CartItemsEntity> cartItems = cart.getCartItems();

        if (cartItems.isEmpty()) {
            log.warn("Cart is empty for userId: {}", userId);
            throw new RuntimeException("Cart is Empty");
        }

        BigDecimal totalAmount = cart.getTotalPrice();
        log.info("Total amount for order: {} for userId: {}", totalAmount, userId);

        OrderEntity order = new OrderEntity();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setOrderStatus("Delivered");
        order.setTotalAmount(totalAmount);

        List<OrderItemsEntity> orderItems = cartItems.stream().map(cartItem -> {
            OrderItemsEntity orderItem = new OrderItemsEntity();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPriceAtPurchase(cartItem.getTotalPrice());
            return orderItem;
        }).collect(Collectors.toList());

        order.setOrderItems(orderItems);
        orderRepository.save(order);
        log.info("Order saved successfully for userId: {}", userId);

        cartItems.clear();
        cart.setTotalPrice(BigDecimal.ZERO);
        cartRepository.save(cart);
        log.info("Cart cleared for userId: {}", userId);

        return new OrderDTO(order);
    }

    @Transactional
    public List<OrderDTO> getOrderHistory(Long userId) {
        log.info("Fetching order history for userId: {}", userId);

        List<OrderDTO> orderHistory = orderRepository.findByUserId(userId).stream()
                .map(order -> {
                    OrderDTO orderDTO = new OrderDTO(order);
                    orderDTO.setOrderItems(order.getOrderItems().stream()
                            .map(item -> new OrderItemsDTO(
                                    item.getProduct().getId(),
                                    item.getProduct().getName(),
                                    item.getQuantity(),
                                    item.getPriceAtPurchase()
                            )).collect(Collectors.toList()));
                    return orderDTO;
                }).collect(Collectors.toList());

        log.info("Fetched {} orders for userId: {}", orderHistory.size(), userId);
        return orderHistory;
    }
    
    @Transactional
    public OrderDTO getOrderById(Long orderId, Long userId) {
        log.info("Fetching order details for orderId: {}", orderId);

        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> {
                    log.error("Order not found for orderId: {}", orderId);
                    return new ResourceNotFoundException("Order not found");
                });
        
        if(!order.getUser().getId().equals(userId)) {
            log.error("Unauthorized access attempt by userId: {} for orderId: {}", userId, orderId);
        	throw new ResourceNotFoundException("You cannot access this order");
        }

        OrderDTO orderDTO = new OrderDTO(order);
        orderDTO.setOrderItems(order.getOrderItems().stream()
                .map(item -> new OrderItemsDTO(
                        item.getProduct().getId(),
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getPriceAtPurchase()
                )).collect(Collectors.toList()));

        log.info("Order details fetched successfully for orderId: {}", orderId);
        return orderDTO;
    }

}
