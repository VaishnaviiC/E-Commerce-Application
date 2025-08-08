package com.e_commerce.shopping.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.e_commerce.shopping.Entity.CartEntity;
import com.e_commerce.shopping.Entity.UserEntity;

@Repository
public interface CartRepository extends JpaRepository<CartEntity, Long>{
	
    Optional<CartEntity> findByUser(UserEntity user);

}
