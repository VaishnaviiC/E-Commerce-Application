package com.e_commerce.shopping.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.e_commerce.shopping.DTO.UserDTO;
import com.e_commerce.shopping.Entity.UserEntity;
import com.e_commerce.shopping.Repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;
	
	@Transactional
    public String checkIfUserExists(UserDTO userDTO) {
        if (userRepository.findByEmail(userDTO.getEmail()).isPresent()) {
            return "Email already exists. Please use a different email.";
        }

        if (userRepository.findByUsername(userDTO.getUsername()).isPresent()) {
            return "Username already exists. Please choose another username.";
        }

        if (userRepository.findByPhoneNumber(userDTO.getPhoneNumber()).isPresent()) {
            return "Phone number already exists. Please use a different number.";
        }

        if (userRepository.findByPassword(userDTO.getPassword()).isPresent()) {
            return "Try another combination as this password is already in use.";
        }

        return null; 
    }
    
    @Transactional
    public UserDTO registerUser(UserDTO userDTO) {
        log.info("Attempting to register user with email: {}", userDTO.getEmail());
        
        UserEntity user = new UserEntity();
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setEmail(userDTO.getEmail());
        user.setPhoneNumber(userDTO.getPhoneNumber());
        user.setAddress1(userDTO.getAddress1());
        user.setAddress2(userDTO.getAddress2());
        user.setCountry(userDTO.getCountry());
        user.setState(userDTO.getState());
        user.setCity(userDTO.getCity());
        user.setPincode(userDTO.getPincode());
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        
        UserEntity savedUser = userRepository.save(user);
        log.info("User registered successfully with ID: {}", savedUser.getId());

        return new UserDTO(savedUser);
    }	
	
	public UserDTO loginUser(String username, String password){
		
        log.info("Attempting login for username: {}", username);

		UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Invalid username"));
        log.info("User found for username: {}, validating password", username);

		if(!user.getPassword().equals(password)) {
            log.error("Password validation failed for username: {}", username);
			throw new IllegalArgumentException("Invalid password");
		}
		
        log.info("Login successful for username: {}", username);
		return new UserDTO(user);
		
	}
	
	@Transactional
	public boolean forgetPassword(String username, String newPassword) {
	    log.info("Processing password change for username: {}", username);

	    UserEntity user = userRepository.findByUsername(username)
	            .orElseThrow(() -> new IllegalArgumentException("Username not found"));

	    user.setPassword(newPassword);
	    userRepository.save(user);

	    log.info("Password updated successfully for username: {}", username);
		return true;

	}

}
