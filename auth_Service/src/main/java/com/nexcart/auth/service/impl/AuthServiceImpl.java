package com.nexcart.auth.service.impl;

import java.time.LocalDateTime;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.nexcart.auth.dto.request.RegisterRequestDto;
import com.nexcart.auth.dto.response.RegisterResponseDto;
import com.nexcart.auth.entity.User;
import com.nexcart.auth.enums.Role;
import com.nexcart.auth.enums.UserStatus;
import com.nexcart.auth.exception.EmailAlreadyExistsException;
import com.nexcart.auth.exception.PhoneNumberAlreadyExistsException;
import com.nexcart.auth.repository.UserRepository;
import com.nexcart.auth.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    
    private final PasswordEncoder passwordEncoder;

    AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

	@Override
	public RegisterResponseDto registerUser(RegisterRequestDto registerRequestDto) {
	
		if(userRepository.existsByEmail(registerRequestDto.getEmail())) {
			throw new EmailAlreadyExistsException("Email Already Exists...");
		}
		if(userRepository.existsByPhoneNumber(registerRequestDto.getPhoneNumber())) {
			throw new PhoneNumberAlreadyExistsException("PhoneNumber Already Exists...");
		}
		
		User user = User.builder()
			.firstName(registerRequestDto.getFirstName())
			.lastName(registerRequestDto.getLastName())
			.email(registerRequestDto.getEmail())
			.phoneNumber(registerRequestDto.getPhoneNumber())
			.password(passwordEncoder.encode(registerRequestDto.getPassword()))
			.createdAt(LocalDateTime.now())
			.role(Role.CUSTOMER)
			.status(UserStatus.ACTIVE)
			.updatedAt(LocalDateTime.now())
			.build();
		
		User savedUser = userRepository.save(user);
		
		RegisterResponseDto registerResponseDto = RegisterResponseDto.builder()	
			.userId(savedUser.getUserId())
			.firstName(savedUser.getFirstName())
			.lastName(savedUser.getLastName())
			.email(savedUser.getEmail())
			.message("User Register Successfully.")
			.build();
		
		return registerResponseDto;
	}

	

	

}
