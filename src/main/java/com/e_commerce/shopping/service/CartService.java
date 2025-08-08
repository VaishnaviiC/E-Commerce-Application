package com.e_commerce.shopping.service;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.e_commerce.shopping.DTO.CartDTO;
import com.e_commerce.shopping.Entity.CartEntity;
import com.e_commerce.shopping.Entity.CartItemsEntity;
import com.e_commerce.shopping.Entity.ProductEntity;
import com.e_commerce.shopping.Entity.UserEntity;
import com.e_commerce.shopping.Exception.ResourceNotFoundException;
import com.e_commerce.shopping.Repository.CartItemsRepository;
import com.e_commerce.shopping.Repository.CartRepository;
import com.e_commerce.shopping.Repository.ProductRepository;
import com.e_commerce.shopping.Repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CartService {

	@Autowired
	private CartRepository cartRepository;

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private CartItemsRepository cartItemsRepository;

	@Autowired
	private UserRepository userRepository;

	public CartDTO getCart(Long userId) {
		log.info("Fetching cart for user ID: {}", userId);
		CartEntity cart = findOrCreateCart(userId);
		log.info("Returning cart for user ID: {}", userId);
		return new CartDTO(cart);
	}

	private CartEntity findOrCreateCart(Long userId) {
		log.info("Finding or creating cart for user ID: {}", userId);
		UserEntity user = userRepository.findById(userId).orElseThrow(() -> {
			log.error("User not found with ID: {}", userId);
			return new ResourceNotFoundException("User not found");
		});
		return cartRepository.findByUser(user).orElseGet(() -> {
			CartEntity cart = new CartEntity();
			cart.setUser(user);
			cart.setTotalPrice(BigDecimal.ZERO);
			log.info("Creating new cart for user ID: {}", userId);
			return cartRepository.save(cart);
		});
	}
	
	@Transactional
	public CartDTO addOrUpdateCartItem(Long userId, Long productId, int quantity) {
		log.info("Adding/updating product ID: {} with quantity: {} to cart for user ID: {}", productId, quantity,
				userId);
		CartEntity cart = findOrCreateCart(userId);
		
		ProductEntity product = productRepository.findById(productId).orElseThrow(() -> {
			log.error("Product not found with ID: {}", productId);
			return new ResourceNotFoundException("Product not found");
		});

		Optional<CartItemsEntity> existingItem = cartItemsRepository.findByCartAndProduct(cart, product);

		CartItemsEntity cartItem = existingItem.orElseGet(() -> new CartItemsEntity(cart, product));
		cartItem.setQuantity(cartItem.getQuantity() + quantity);
		cartItem.setTotalPrice(product.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));

		cartItemsRepository.save(cartItem);
		updateCartTotal(cart);
		log.info("Product ID: {} added/updated successfully in cart for user ID: {}", productId, userId);
		return new CartDTO(cart);
	}
	
	private void updateCartTotal(CartEntity cart) {
		BigDecimal total = cart.getCartItems().stream().map(CartItemsEntity::getTotalPrice).reduce(BigDecimal.ZERO,
				BigDecimal::add);
		cart.setTotalPrice(total);
		cartRepository.save(cart);
		log.info("Updated total price for cart ID: {} to {}", cart.getId(), total);

	}

	@Transactional
	public CartDTO updateCartItem(Long userId, Long productId, int quantity) {
		if (quantity < 0) {
			log.error("Invalid quantity: {}. Quantity must be greater than 0", quantity);
			throw new IllegalArgumentException("Quantity must be greater than 0");
		}

		log.info("Updating product ID: {} with quantity: {} in cart for user ID: {}", productId, quantity, userId);
		CartEntity cart = findOrCreateCart(userId);
		CartItemsEntity item = getCartItem(cart, productId);
		item.setQuantity(quantity);
		item.setTotalPrice(item.getProduct().getPrice().multiply(BigDecimal.valueOf(quantity)));

		cartItemsRepository.save(item);
		updateCartTotal(cart);
		log.info("Product ID: {} updated successfully in cart for user ID: {}", productId, userId);
		return new CartDTO(cart);
	}
	
	private CartItemsEntity getCartItem(CartEntity cart, Long productId) {
		return cartItemsRepository.findByCartAndProductId(cart, productId).orElseThrow(() -> {
			log.error("Product ID: {} not found in cart for user ID: {}", productId, cart.getUser().getId());
			return new ResourceNotFoundException("Product not found in cart");
		});
	}

	@Transactional
	public CartDTO removeProduct(Long userId, Long productId) {
		log.info("Removing product ID: {} from cart for user ID: {}", productId, userId);

		CartEntity cart = findOrCreateCart(userId);
		CartItemsEntity item = getCartItem(cart, productId);

		cartItemsRepository.delete(item);

		cart.getCartItems().removeIf(cartItem -> cartItem.getProduct().getId().equals(productId));

		updateCartTotal(cart);

		log.info("Product ID: {} removed successfully from cart for user ID: {}", productId, userId);
		return new CartDTO(cart);
	}

	@Transactional
	public void clearCart(Long userId) {
		log.info("Clearing cart for user ID: {}", userId);

		CartEntity cart = findOrCreateCart(userId);

		cartItemsRepository.deleteAll(cart.getCartItems());

		cart.getCartItems().clear();

		cart.setTotalPrice(BigDecimal.ZERO);
		cartRepository.save(cart);

		log.info("Cart cleared successfully for user ID: {}", userId);
	}

}
