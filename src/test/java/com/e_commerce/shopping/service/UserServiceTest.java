package com.e_commerce.shopping.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.e_commerce.shopping.DTO.UserDTO;
import com.e_commerce.shopping.Entity.UserEntity;
import com.e_commerce.shopping.Repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

//@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private UserDTO userDTO;

	@BeforeEach
	void beforeEach() {
		MockitoAnnotations.openMocks(this);
	}
	
    @BeforeEach
    void setUp() {
        userDTO = new UserDTO();
        userDTO.setFirstName("John");
        userDTO.setLastName("Doe");
        userDTO.setEmail("test@example.com");
        userDTO.setPhoneNumber("1234567890");
        userDTO.setUsername("testuser");
        userDTO.setPassword("Password@123");
    }

    @Test
    void shouldReturnErrorMessageWhenEmailExists() {
        when(userRepository.findByEmail(userDTO.getEmail())).thenReturn(Optional.of(convertToEntity(userDTO)));

        String result = userService.checkIfUserExists(userDTO);

        assertEquals("Email already exists. Please use a different email.", result);
    }

    @Test
    void shouldReturnErrorMessageWhenUsernameExists() {
        when(userRepository.findByUsername(userDTO.getUsername())).thenReturn(Optional.of(convertToEntity(userDTO)));

        String result = userService.checkIfUserExists(userDTO);

        assertEquals("Username already exists. Please choose another username.", result);
    }

    @Test
    void shouldReturnErrorMessageWhenPhoneNumberExists() {
        when(userRepository.findByPhoneNumber(userDTO.getPhoneNumber())).thenReturn(Optional.of(convertToEntity(userDTO)));

        String result = userService.checkIfUserExists(userDTO);

        assertEquals("Phone number already exists. Please use a different number.", result);
    }

    @Test
    void shouldReturnNullWhenNoConflictExists() {
        when(userRepository.findByEmail(userDTO.getEmail())).thenReturn(Optional.empty());
        when(userRepository.findByUsername(userDTO.getUsername())).thenReturn(Optional.empty());
        when(userRepository.findByPhoneNumber(userDTO.getPhoneNumber())).thenReturn(Optional.empty());

        String result = userService.checkIfUserExists(userDTO);

        assertNull(result);
    }

    @Test
    void shouldRegisterUserSuccessfully() {
        when(userRepository.save(any(UserEntity.class))).thenReturn(convertToEntity(userDTO));

        UserDTO result = userService.registerUser(userDTO);

        assertNotNull(result);
        assertEquals(userDTO.getEmail(), result.getEmail());
        assertEquals(userDTO.getUsername(), result.getUsername());
    }

    @Test
    void shouldLoginUserSuccessfully() {
        when(userRepository.findByUsername(userDTO.getUsername())).thenReturn(Optional.of(convertToEntity(userDTO)));

        UserDTO result = userService.loginUser(userDTO.getUsername(), userDTO.getPassword());

        assertNotNull(result);
        assertEquals(userDTO.getUsername(), result.getUsername());
    }

    @Test
    void shouldThrowExceptionWhenUsernameNotFound() {
        when(userRepository.findByUsername("invaliduser")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            userService.loginUser("invaliduser", userDTO.getPassword());
        });
    }

    @Test
    void shouldThrowExceptionWhenPasswordIsIncorrect() {
        when(userRepository.findByUsername(userDTO.getUsername())).thenReturn(Optional.of(convertToEntity(userDTO)));

        assertThrows(IllegalArgumentException.class, () -> {
            userService.loginUser(userDTO.getUsername(), "wrongpassword");
        });
    }

    @Test
    void shouldChangePasswordSuccessfully() {
        when(userRepository.findByUsername(userDTO.getUsername())).thenReturn(Optional.of(convertToEntity(userDTO)));

        boolean result = userService.forgetPassword(userDTO.getUsername(), "NewPassword@123");

        assertTrue(result);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFoundForPasswordChange() {
        when(userRepository.findByUsername("invaliduser")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            userService.forgetPassword("invaliduser", "NewPassword@123");
        });
    }

    private UserEntity convertToEntity(UserDTO dto) {
        UserEntity entity = new UserEntity();
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setEmail(dto.getEmail());
        entity.setPhoneNumber(dto.getPhoneNumber());
        entity.setUsername(dto.getUsername());
        entity.setPassword(dto.getPassword());
        return entity;
    }
}
