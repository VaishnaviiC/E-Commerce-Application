package com.e_commerce.shopping.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.e_commerce.shopping.Entity.OrderItemsEntity;

@Repository
public interface OrderItemsRepository extends JpaRepository<OrderItemsEntity, Long>{
	
	List<OrderItemsEntity> findByOrderId(Long orderId);
}
