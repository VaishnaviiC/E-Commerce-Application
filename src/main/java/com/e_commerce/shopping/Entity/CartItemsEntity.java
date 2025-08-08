package com.e_commerce.shopping.Entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="cart_items")
public class CartItemsEntity {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="cart_id")
	private CartEntity cart;
	
	@ManyToOne
	@JoinColumn(name="product_id")
	private ProductEntity product;
	
	private int quantity;
	
	@Column(name="total_price")
	private BigDecimal totalPrice;
	
	public CartItemsEntity(CartEntity cart, ProductEntity product) {
        this.cart = cart;
        this.product = product;
    }
}
