package com.e_commerce.shopping.DTO;

import com.e_commerce.shopping.Entity.UserEntity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserDTO {
	
	private Long id;

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Pattern(regexp = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$",
    	    message = "Invalid email format")
    @NotBlank(message="Email is required")
    private String email;

    @Pattern(regexp= "\\d{10}", message="Phone number must be 10 digits")
    private String phoneNumber;

    @Size(max=30, message="Address 1 cannot exceed 30 characters")
    private String address1;

    @Size(max=30, message = "Address 2 cannot exceed 30 characters")
    private String address2;

    @NotBlank(message = "Country is required")
    private String country;

    @NotBlank(message = "State is required")
    private String state;

    @NotBlank(message = "City is required")
    private String city;

    @Pattern(regexp="\\d{6}", message = "Pincode must be 6 digits")
    private String pincode;

    @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*\\d)[a-zA-Z0-9]{1,20}$", message = "Username must be alphanumeric and up to 20 characters")
    @NotBlank(message = "Username is required")
    private String username;

    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&#])[A-Za-z\\d@$!%*?&#]{8,}$",
            message = "Password must be at least 8 characters long, with one uppercase, one lowercase, one number, and one special character")
    @NotBlank(message = "Password is required")
    private String password;
    
    public UserDTO(UserEntity entity) {
    	this.id = entity.getId();
        this.firstName = entity.getFirstName();
        this.lastName = entity.getLastName();
        this.email = entity.getEmail();
        this.phoneNumber = entity.getPhoneNumber();
        this.address1 = entity.getAddress1();
        this.address2 = entity.getAddress2();
        this.country = entity.getCountry();
        this.state = entity.getState();
        this.city = entity.getCity();
        this.pincode = entity.getPincode();
        this.username = entity.getUsername();
        this.password = entity.getPassword();
    }

}
