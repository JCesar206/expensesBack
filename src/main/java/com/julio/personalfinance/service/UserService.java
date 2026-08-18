package com.julio.personalfinance.service;

import com.julio.personalfinance.entity.User;
import com.julio.personalfinance.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public UserService(
		UserRepository userRepository,
		PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	public User findById(Long id) {
		return userRepository.findById(id)
			.orElseThrow(() -> new RuntimeException("User not found"));
	}
	
	public User register(String name, String email, String password) {
		if (userRepository.existsByEmail(email)) {
			throw new RuntimeException("Email already registered");
		}
		User user = new User();
		
		user.setName(name);
		user.setEmail(email);
		user.setPassword(passwordEncoder.encode(password));
		
		return userRepository.save(user);
	}
}