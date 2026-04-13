package com.foodorder.food_ordering_system.service;

import com.foodorder.food_ordering_system.entity.User;
import com.foodorder.food_ordering_system.exception.ResourceNotFoundException;
import com.foodorder.food_ordering_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
    }

    public String deleteUser(Long id) {
        getUserById(id);
        userRepository.deleteById(id);
        logger.info("User deleted: {}", id);
        return "User deleted successfully!";
    }
}