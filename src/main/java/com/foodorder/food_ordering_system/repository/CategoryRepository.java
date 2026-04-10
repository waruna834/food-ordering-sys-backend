package com.foodorder.food_ordering_system.repository;

import com.foodorder.food_ordering_system.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    // Check if category name already exists
    Boolean existsByName(String name);

    // Find category by name
    Optional<Category> findByName(String name);
}