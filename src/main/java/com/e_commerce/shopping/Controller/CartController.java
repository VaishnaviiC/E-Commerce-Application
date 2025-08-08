package com.e_commerce.shopping.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.e_commerce.shopping.DTO.CartDTO;
import com.e_commerce.shopping.service.CartService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<CartDTO> getCart(@PathVariable Long userId) {
        log.info("Received request to fetch cart for user ID: {}", userId);
        return ResponseEntity.ok(cartService.getCart(userId));
    }

    @PostMapping("/{userId}/add")
    public ResponseEntity<CartDTO> addToCart(
            @PathVariable Long userId,
            @RequestParam Long productId,
            @RequestParam int quantity) {
            try {
                return ResponseEntity.ok(cartService.addOrUpdateCartItem(userId, productId, quantity));
            } catch (Exception e) {
                log.error("Error adding product to cart for user {}: {}", userId, e.getMessage());
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
    }

    @PutMapping("/{userId}/update/{productId}")
    public ResponseEntity<CartDTO> updateCartItem(
            @PathVariable Long userId,
            @PathVariable Long productId,
            @RequestParam int quantity) {
        log.info("Received request to update product ID: {} with new quantity: {} in cart for user ID: {}", productId, quantity, userId);
        return ResponseEntity.ok(cartService.updateCartItem(userId, productId, quantity));
    }

    @DeleteMapping("/{userId}/remove/{productId}")
    public ResponseEntity<CartDTO> removeProductFromCart(
            @PathVariable Long userId,
            @PathVariable Long productId) {
    	if (productId == null) {
            return ResponseEntity.badRequest().build(); 
        }
        log.info("Received request to remove product ID: {} from cart for user ID: {}", productId, userId);
        return ResponseEntity.ok(cartService.removeProduct(userId, productId));
    }

    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<String> clearCart(@PathVariable Long userId) {
        log.info("Received request to clear cart for user ID: {}", userId);
        cartService.clearCart(userId);
        log.info("Cart cleared successfully for user ID: {}", userId);
        return ResponseEntity.ok().build();    
    }
}
