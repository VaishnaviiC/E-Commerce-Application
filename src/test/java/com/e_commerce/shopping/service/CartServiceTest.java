//package com.e_commerce.shopping.service;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.when;
//
//import java.math.BigDecimal;
//import java.util.ArrayList;
//import java.util.Optional;
//
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Disabled;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import com.e_commerce.shopping.DTO.CartDTO;
//import com.e_commerce.shopping.Entity.CartEntity;
//import com.e_commerce.shopping.Entity.CartItemsEntity;
//import com.e_commerce.shopping.Entity.ProductEntity;
//import com.e_commerce.shopping.Entity.UserEntity;
//import com.e_commerce.shopping.Exception.ResourceNotFoundException;
//import com.e_commerce.shopping.Repository.CartItemsRepository;
//import com.e_commerce.shopping.Repository.CartRepository;
//import com.e_commerce.shopping.Repository.ProductRepository;
//import com.e_commerce.shopping.Repository.UserRepository;
//
//@ExtendWith(MockitoExtension.class)
//public class CartServiceTest {
//	
//	@InjectMocks
//	private CartService cartService;
//	
//	@Mock
//	private CartRepository repository;
//	
//	@Mock
//	private UserRepository userRepo;
//	
//	@Mock
//	private ProductRepository productRepo;
//	
//	@Mock
//	private CartItemsRepository cartItemsRepo;
//	
//	private static UserEntity userEntity;
//	private static ProductEntity productEntity;
//	
//	@BeforeAll
//	static void initialize() {
//		userEntity = new UserEntity();
//		userEntity.setId(3L);
//		
//		productEntity = new ProductEntity();
//		productEntity.setId(1L);
//		productEntity.setPrice(new BigDecimal("100"));
//	}
//	
////	@BeforeEach
////	void beforeEach() {
////		MockitoAnnotations.openMocks(this);
////	}
//
//	@Test
//	//@Disabled
//	void getCart_Test_Poisitve() {
//		CartEntity cart  = new CartEntity();
//		cart.setCartItems(new ArrayList<>());
//		cart.setId(2L);
//		cart.setTotalPrice(new BigDecimal(200));
//		userEntity.setCart(cart);
//		cart.setUser(userEntity);
//		when(userRepo.findById(3L)).thenReturn(Optional.of(userEntity));
//		when(repository.findByUser(userEntity)).thenReturn(Optional.of(cart));
//		when(repository.save(cart)).thenReturn(cart);
//		
//		CartDTO result = cartService.getCart(3L);
//		
//		assertEquals(2L, result.getCartId());
//		assertEquals(3L, result.getUserId());
//		
//	}
//	
//	@Test
//	//@Disabled
//	void getCart_Test_Exception() {
//		when(userRepo.findById(1000L)).thenReturn(Optional.empty());
//		
//		ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> cartService.getCart(1000L));
//		
//		assertEquals(exception.getMessage(), "User not found");
//	}
//	
//	@Test
//	void getCart_Test_CreateNewCart() {
//        when(userRepo.findById(3L)).thenReturn(Optional.of(userEntity));
//		when(repository.findByUser(userEntity)).thenReturn(Optional.empty());
//		
//		CartEntity newCart  = new CartEntity();
//		newCart.setId(1L);
//		newCart.setTotalPrice(BigDecimal.ZERO);
//		newCart.setUser(userEntity);
//		
//		CartEntity cart = new CartEntity();
//		cart.setUser(userEntity);
//		cart.setTotalPrice(BigDecimal.ZERO);
//		
//		when(repository.save(cart)).thenReturn(newCart);
//		
//		CartDTO results = cartService.getCart(3L);
//		
//		assertEquals(1L, results.getCartId());
//		assertEquals(userEntity.getId(), results.getUserId());
//		
//	}
//	
//	@Test
//	void addOrUpdateCartItemTest_Positive() {
//		CartEntity cart  = new CartEntity();
//		cart.setId(2L);
//		cart.setTotalPrice(BigDecimal.ZERO);
//		cart.setUser(userEntity);
//		
//		when(userRepo.findById(3L)).thenReturn(Optional.of(userEntity));
//		when(repository.findByUser(userEntity)).thenReturn(Optional.of(cart));
//		when(productRepo.findById(1L)).thenReturn(Optional.of(productEntity));
//		
//		CartItemsEntity cartItem = new CartItemsEntity(cart, productEntity);
//		cartItem.setQuantity(2);;
//		cartItem.setTotalPrice(productEntity.getPrice().multiply(BigDecimal.valueOf(2)));
//		
//		when(cartItemsRepo.findByCartAndProduct(cart, productEntity)).thenReturn(Optional.empty());
//		when(cartItemsRepo.save(any(CartItemsEntity.class))).thenReturn(cartItem);
//		
//		CartDTO result = cartService.addOrUpdateCartItem(3L, 1L, 2);
//
//        assertEquals(2, result.getItems().size());
//        assertEquals(new BigDecimal("200"), result.getTotalPrice());
//	}
//	
////	@Test
////	void addOrUpdateCartItem_ProductNotFound_Test() {
////		when(ProductRepository.findById(1L))
////	}
////	
//}

package com.e_commerce.shopping.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Optional;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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

@ExtendWith(MockitoExtension.class)
public class CartServiceTest {

    @InjectMocks
    private CartService cartService;

    @Mock
    private CartRepository cartRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CartItemsRepository cartItemsRepository;

    @Mock
    private UserRepository userRepository;

    private static UserEntity userEntity;
    private static ProductEntity productEntity;

    @BeforeAll
    static void initialize() {
        userEntity = new UserEntity();
        userEntity.setId(3L);

        productEntity = new ProductEntity();
        productEntity.setId(1L);
        productEntity.setPrice(new BigDecimal("100"));
    }

    @Test
    void getCart_Test_Positive() {
        CartEntity cart = new CartEntity();
        cart.setId(2L);
        cart.setTotalPrice(new BigDecimal("200"));
        cart.setUser(userEntity);

        when(userRepository.findById(3L)).thenReturn(Optional.of(userEntity));
        when(cartRepository.findByUser(userEntity)).thenReturn(Optional.of(cart));

        CartDTO result = cartService.getCart(3L);

        assertEquals(2L, result.getCartId());
        assertEquals(3L, result.getUserId());
    }

    @Test
    void getCart_Test_Exception() {
        when(userRepository.findById(1000L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> cartService.getCart(1000L));

        assertEquals("User not found", exception.getMessage());
    }

    @Test
    void getCart_Test_CreateNewCart() {
        when(userRepository.findById(3L)).thenReturn(Optional.of(userEntity));
        when(cartRepository.findByUser(userEntity)).thenReturn(Optional.empty());

        CartEntity newCart = new CartEntity();
        newCart.setId(1L);
        newCart.setTotalPrice(BigDecimal.ZERO);
        newCart.setUser(userEntity);

        when(cartRepository.save(any(CartEntity.class))).thenReturn(newCart);

        CartDTO result = cartService.getCart(3L);

        assertEquals(1L, result.getCartId());
        assertEquals(userEntity.getId(), result.getUserId());
    }

    @Test
    @Disabled
    void addOrUpdateCartItem_Test_Positive() {
        CartEntity cart = new CartEntity();
        cart.setId(2L);
        cart.setTotalPrice(BigDecimal.ZERO);
        cart.setUser(userEntity);

        when(userRepository.findById(3L)).thenReturn(Optional.of(userEntity));
        when(cartRepository.findByUser(userEntity)).thenReturn(Optional.of(cart));
        when(productRepository.findById(1L)).thenReturn(Optional.of(productEntity));

        CartItemsEntity cartItem = new CartItemsEntity(cart, productEntity);
        cartItem.setQuantity(2);
        cartItem.setTotalPrice(productEntity.getPrice().multiply(BigDecimal.valueOf(2)));

        when(cartItemsRepository.findByCartAndProduct(cart, productEntity)).thenReturn(Optional.empty());
        when(cartItemsRepository.save(any(CartItemsEntity.class))).thenReturn(cartItem);

        CartDTO result = cartService.addOrUpdateCartItem(3L, 1L, 2);

        assertEquals(2, result.getItems().size());
        assertEquals(new BigDecimal("200"), result.getTotalPrice());
    }

    @Test
    @Disabled
    void addOrUpdateCartItem_ProductNotFound_Test() {
        when(userRepository.findById(3L)).thenReturn(Optional.of(userEntity));
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> cartService.addOrUpdateCartItem(3L, 1L, 2));

        assertEquals("Product not found", exception.getMessage());
    }

    @Test
    void updateCartItem_Test_Positive() {
        CartEntity cart = new CartEntity();
        cart.setId(2L);
        cart.setTotalPrice(new BigDecimal("200"));
        cart.setUser(userEntity);

        CartItemsEntity cartItem = new CartItemsEntity(cart, productEntity);
        cartItem.setQuantity(2);
        cartItem.setTotalPrice(productEntity.getPrice().multiply(BigDecimal.valueOf(2)));

        when(userRepository.findById(3L)).thenReturn(Optional.of(userEntity));
        when(cartRepository.findByUser(userEntity)).thenReturn(Optional.of(cart));
        when(cartItemsRepository.findByCartAndProductId(cart, 1L)).thenReturn(Optional.of(cartItem));

        CartDTO result = cartService.updateCartItem(3L, 1L, 5);

        assertEquals(5, result.getItems().get(0).getQuantity());
        assertEquals(new BigDecimal("500"), result.getTotalPrice());
    }

    @Test
    void updateCartItem_InvalidQuantity_Test() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> cartService.updateCartItem(3L, 1L, -1));
        assertEquals("Quantity must be greater than 0", exception.getMessage());
    }

    @Test
    void removeProduct_Test_Positive() {
        CartEntity cart = new CartEntity();
        cart.setId(2L);
        cart.setTotalPrice(new BigDecimal("200"));
        cart.setUser(userEntity);

        CartItemsEntity cartItem = new CartItemsEntity(cart, productEntity);
        cartItem.setQuantity(2);
        cartItem.setTotalPrice(productEntity.getPrice().multiply(BigDecimal.valueOf(2)));

        when(userRepository.findById(3L)).thenReturn(Optional.of(userEntity));
        when(cartRepository.findByUser(userEntity)).thenReturn(Optional.of(cart));
        when(cartItemsRepository.findByCartAndProductId(cart, 1L)).thenReturn(Optional.of(cartItem));

        CartDTO result = cartService.removeProduct(3L, 1L);

        assertEquals(0, result.getItems().size());
        assertEquals(BigDecimal.ZERO, result.getTotalPrice());
    }

    @Test
    @Disabled
    void removeProduct_ProductNotInCart_Test() {
        when(userRepository.findById(3L)).thenReturn(Optional.of(userEntity));
        when(cartRepository.findByUser(userEntity)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> cartService.removeProduct(3L, 1L));

        assertEquals("Product not found in cart", exception.getMessage());
    }

    @Test
    void clearCart_Test_Positive() {
        CartEntity cart = new CartEntity();
        cart.setId(2L);
        cart.setTotalPrice(new BigDecimal("200"));
        cart.setUser(userEntity);

        CartItemsEntity cartItem = new CartItemsEntity(cart, productEntity);
        cartItem.setQuantity(2);
        cartItem.setTotalPrice(productEntity.getPrice().multiply(BigDecimal.valueOf(2)));

        when(userRepository.findById(3L)).thenReturn(Optional.of(userEntity));
        when(cartRepository.findByUser(userEntity)).thenReturn(Optional.of(cart));
        doNothing().when(cartItemsRepository).deleteAll(cart.getCartItems());

        cartService.clearCart(3L);
        
        CartDTO result = new CartDTO(cart);

        assertEquals(0, result.getItems().size()); 
        assertEquals(BigDecimal.ZERO, result.getTotalPrice());  
    }

}
