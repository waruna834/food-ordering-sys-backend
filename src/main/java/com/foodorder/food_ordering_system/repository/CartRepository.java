package com.foodorder.food_ordering_system.repository;

import com.foodorder.food_ordering_system.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    // Find cart by the user's ID
    Optional<Cart> findByUserId(Long userId);
}