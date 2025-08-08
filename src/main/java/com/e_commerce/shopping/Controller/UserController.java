package com.e_commerce.shopping.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.e_commerce.shopping.DTO.ChangePasswordDTO;
import com.e_commerce.shopping.DTO.LoginResponseDTO;
import com.e_commerce.shopping.DTO.UserDTO;
import com.e_commerce.shopping.service.UserService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/users")
public class UserController {
	
    @Autowired
    private UserService userService;
    
    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserDTO userDTO) {
        log.info("Received request to register user: {}", userDTO);
        try {
            String errorMessage = userService.checkIfUserExists(userDTO);

            if (errorMessage != null) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(
                    "error", errorMessage
                ));
            }

            UserDTO user = userService.registerUser(userDTO);
            log.info("User registered successfully: {}", user.getEmail());
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "User registered successfully"));

        } catch (Exception e) {
            log.error("Unexpected error during registration: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "error", "An unexpected error occurred"
            ));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody UserDTO userDTO) {
        log.info("Login request received for username: {}", userDTO.getUsername());

        try {
            UserDTO authuser = userService.loginUser(userDTO.getUsername(), userDTO.getPassword());
            log.info("Login successful for user: {}", authuser.getUsername());
            
            LoginResponseDTO responseDTO = new LoginResponseDTO(authuser.getId(),authuser.getUsername(),authuser.getFirstName());
            return ResponseEntity.ok(responseDTO);
            
        } catch (IllegalArgumentException ex) {
            log.error("Login failed for username: {}, reason: {}", userDTO.getUsername(), ex.getMessage());

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                "error", ex.getMessage()
            ));
        }
    }
    
    @PostMapping("/forgetpassword")
    public ResponseEntity<Map<String, String>> changePassword(@Valid @RequestBody ChangePasswordDTO changePasswordDTO) {
        log.info("Password change requested for user: {}", changePasswordDTO.getUsername());
        
        try {
        	boolean isUpdated = userService.forgetPassword(changePasswordDTO.getUsername(), changePasswordDTO.getNewPassword());

        	log.info("Password successfully updated for user: {}", changePasswordDTO.getUsername(), isUpdated);

        	if (isUpdated) {
        		return ResponseEntity.ok(Map.of("message", "Password updated successfully"));
        	} else {
        		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Failed to update password. Please try again."));
        	}
        	
        } catch (IllegalArgumentException ex){
        	log.error("Password change failed for user: {}, reason: {}", changePasswordDTO.getUsername(), ex.getMessage());
        	
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", ex.getMessage()));
            
        }
    }
}
