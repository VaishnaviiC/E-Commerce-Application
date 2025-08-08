package com.e_commerce.shopping.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.e_commerce.shopping.Entity.CartEntity;
import com.e_commerce.shopping.Entity.CartItemsEntity;
import com.e_commerce.shopping.Entity.ProductEntity;

public interface CartItemsRepository extends JpaRepository<CartItemsEntity, Long> {
    Optional<CartItemsEntity> findByCartAndProduct(CartEntity cart, ProductEntity product);
    Optional<CartItemsEntity> findByCartAndProductId(CartEntity cart, Long productId);
   
}
