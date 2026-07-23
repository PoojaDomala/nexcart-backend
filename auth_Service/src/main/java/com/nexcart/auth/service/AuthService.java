package com.nexcart.auth.service;

import org.springframework.http.ResponseEntity;

import com.nexcart.auth.dto.request.RegisterRequestDto;
import com.nexcart.auth.dto.response.RegisterResponseDto;

import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {

	RegisterResponseDto registerUser(RegisterRequestDto registerRequestDto);
	
}
