package com.nexcart.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nexcart.auth.dto.request.RegisterRequestDto;
import com.nexcart.auth.dto.response.RegisterResponseDto;
import com.nexcart.auth.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	private final AuthService authService;
	
	public AuthController(AuthService authService) {
		this.authService = authService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<RegisterResponseDto> reigsterUser(@Valid  @RequestBody RegisterRequestDto registerRequestDto) {
		
		RegisterResponseDto registerUser = authService.registerUser(registerRequestDto);
					
		return ResponseEntity.status(HttpStatus.CREATED).body(registerUser);
	}
	
	
	
}
