package com.foodorder.food_ordering_system.service;

import com.foodorder.food_ordering_system.dto.*;
import com.foodorder.food_ordering_system.entity.Cart;
import com.foodorder.food_ordering_system.entity.User;
import com.foodorder.food_ordering_system.exception.DuplicateResourceException;
import com.foodorder.food_ordering_system.exception.ResourceNotFoundException;
import com.foodorder.food_ordering_system.repository.CartRepository;
import com.foodorder.food_ordering_system.repository.UserRepository;
import com.foodorder.food_ordering_system.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public String register(RegisterRequest request) {

        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already registered: " + request.getEmail());
        }

        // Build and save new user with hashed password
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        userRepository.save(user);

        // Auto-create an empty cart for every new customer
        if (request.getRole().name().equals("CUSTOMER")) {
            Cart cart = Cart.builder()
                    .user(user)
                    .build();
            cartRepository.save(cart);
        }

        logger.info("New user registered: {}", request.getEmail());
        return "User registered successfully!";
    }

    public AuthResponse login(LoginRequest request) {

        // Authenticate using Spring Security
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // If authentication successful, generate token
        String token = jwtUtil.generateToken(request.getEmail());

        // Get user details for response
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        logger.info("User logged in: {}", request.getEmail());
        return new AuthResponse(token, user.getEmail(), user.getRole().name());
    }
}