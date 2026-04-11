package com.foodorder.food_ordering_system.controller;

import com.foodorder.food_ordering_system.dto.FoodItemRequest;
import com.foodorder.food_ordering_system.entity.FoodItem;
import com.foodorder.food_ordering_system.service.FoodItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/foods")
@RequiredArgsConstructor
public class FoodController {

    private final FoodItemService foodItemService;

    // POST /api/foods — ADMIN only
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FoodItem> createFoodItem(
            @Valid @RequestBody FoodItemRequest request) {
        return ResponseEntity.ok(foodItemService.createFoodItem(request));
    }

    // GET /api/foods — All authenticated users
    @GetMapping
    public ResponseEntity<List<FoodItem>> getAllFoodItems() {
        return ResponseEntity.ok(foodItemService.getAllFoodItems());
    }

    // GET /api/foods/{id}
    @GetMapping("/{id}")
    public ResponseEntity<FoodItem> getFoodItemById(@PathVariable Long id) {
        return ResponseEntity.ok(foodItemService.getFoodItemById(id));
    }

    // GET /api/foods/category/{categoryId}
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<FoodItem>> getFoodItemsByCategory(
            @PathVariable Long categoryId) {
        return ResponseEntity.ok(foodItemService.getFoodItemsByCategory(categoryId));
    }

    // GET /api/foods/available
    @GetMapping("/available")
    public ResponseEntity<List<FoodItem>> getAvailableFoodItems() {
        return ResponseEntity.ok(foodItemService.getAvailableFoodItems());
    }

    // GET /api/foods/search?name=burger
    @GetMapping("/search")
    public ResponseEntity<List<FoodItem>> searchFoodItems(
            @RequestParam String name) {
        return ResponseEntity.ok(foodItemService.searchFoodItems(name));
    }

    // PUT /api/foods/{id} — ADMIN only
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FoodItem> updateFoodItem(
            @PathVariable Long id,
            @Valid @RequestBody FoodItemRequest request) {
        return ResponseEntity.ok(foodItemService.updateFoodItem(id, request));
    }

    // DELETE /api/foods/{id} — ADMIN only
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteFoodItem(@PathVariable Long id) {
        return ResponseEntity.ok(foodItemService.deleteFoodItem(id));
    }
}