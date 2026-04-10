package com.foodorder.food_ordering_system.repository;

import com.foodorder.food_ordering_system.entity.FoodItem;
import com.foodorder.food_ordering_system.enums.FoodStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {

    // Get all food items by category
    List<FoodItem> findByCategoryId(Long categoryId);

    // Get all food items by status (AVAILABLE or OUT_OF_STOCK)
    List<FoodItem> findByStatus(FoodStatus status);

    // Search food items by name (case-insensitive)
    List<FoodItem> findByNameContainingIgnoreCase(String name);
}