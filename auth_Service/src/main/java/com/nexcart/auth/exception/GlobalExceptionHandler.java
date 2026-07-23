package com.nexcart.auth.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.nexcart.auth.error.ErrorResponse;
import com.nexcart.auth.error.ErrorResponse.ErrorResponseBuilder;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler{

	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ErrorResponse> handleEmailAlreadyExistsException(EmailAlreadyExistsException ex,
			HttpServletRequest request) {
		ErrorResponse errorResponse = ErrorResponse.builder()
				.timestamp(LocalDateTime.now())
				.status(HttpStatus.CONFLICT.value())
				.error(HttpStatus.CONFLICT.getReasonPhrase())
				.message(ex.getMessage())
				.path(request.getRequestURI())
				.build();
		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(errorResponse);
		
	}
	
	@ExceptionHandler(PhoneNumberAlreadyExistsException.class)
	public ResponseEntity<ErrorResponse> handlePhoneAlreadyExistsException(PhoneNumberAlreadyExistsException ex,
			HttpServletRequest request) {
		
		ErrorResponse message = ErrorResponse.builder()
					.timestamp(LocalDateTime.now())
					.status(HttpStatus.CONFLICT.value())
					.error(HttpStatus.CONFLICT.getReasonPhrase())
					.path(request.getRequestURI())
					.message(ex.getMessage())
					.build();
		return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
		
	}
	
}
