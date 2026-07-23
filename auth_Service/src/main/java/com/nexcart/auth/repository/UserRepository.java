package com.nexcart.auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexcart.auth.dto.request.RegisterRequestDto;
import com.nexcart.auth.dto.response.RegisterResponseDto;
import com.nexcart.auth.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	boolean existsByEmail(String email);
	
	boolean existsByPhoneNumber(String phoneNumber);
	
	Optional<User> findByEmail(String email);

	
	
}
