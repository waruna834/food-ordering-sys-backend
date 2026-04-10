package com.foodorder.food_ordering_system.repository;

import com.foodorder.food_ordering_system.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    // Find a specific cart item by cart ID and food item ID
    // Useful to check if item already exists in cart before adding
    Optional<CartItem> findByCartIdAndFoodItemId(Long cartId, Long foodItemId);
}