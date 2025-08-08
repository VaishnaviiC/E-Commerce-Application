package com.e_commerce.shopping.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.e_commerce.shopping.Entity.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long>{
		
	Optional<UserEntity> findByUsername(String username);
	Optional<UserEntity> findByEmail(String email);
	
    Optional<UserEntity> findById(Long id);
	Optional<UserEntity> findByPhoneNumber(String phoneNumber);
	Optional<UserEntity> findByPassword(String password);

}
