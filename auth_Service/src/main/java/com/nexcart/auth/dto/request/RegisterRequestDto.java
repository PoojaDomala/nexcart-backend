package com.nexcart.auth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequestDto {

	@NotBlank(message ="First Name is required")
	private String firstName;
	
	@NotBlank(message ="Last Name is required")
	private String lastName;
	
	@NotBlank(message ="Email is required")
	@Email(message ="not valid format")
	private String email;
	
	@NotBlank(message ="Password is required")
	@Size(min = 8, max = 20, message ="The password should contains size of minimum 8 and maximum is 20")
	private String password;
	
	@NotBlank(message ="phoneNumber is required")
	@Pattern(regexp = "^[6-9]\\d{9}$", message="Phone number must contain 10 digits and start with 6-9")
	private String phoneNumber;
	
	
}
