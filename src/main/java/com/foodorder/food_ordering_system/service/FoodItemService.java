package com.foodorder.food_ordering_system.service;

import com.foodorder.food_ordering_system.dto.FoodItemRequest;
import com.foodorder.food_ordering_system.entity.Category;
import com.foodorder.food_ordering_system.entity.FoodItem;
import com.foodorder.food_ordering_system.enums.FoodStatus;
import com.foodorder.food_ordering_system.exception.ResourceNotFoundException;
import com.foodorder.food_ordering_system.repository.FoodItemRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FoodItemService {

    private static final Logger logger = LoggerFactory.getLogger(FoodItemService.class);
    private final FoodItemRepository foodItemRepository;
    private final CategoryService categoryService;

    public FoodItem createFoodItem(FoodItemRequest request) {
        Category category = categoryService.getCategoryById(request.getCategoryId());
        FoodItem foodItem = FoodItem.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .imageUrl(request.getImageUrl())
                .status(request.getStatus())
                .category(category)
                .build();
        logger.info("Food item created: {}", request.getName());
        return foodItemRepository.save(foodItem);
    }

    public List<FoodItem> getAllFoodItems() {
        return foodItemRepository.findAll();
    }

    public FoodItem getFoodItemById(Long id) {
        return foodItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Food item not found with id: " + id));
    }

    public List<FoodItem> getFoodItemsByCategory(Long categoryId) {
        return foodItemRepository.findByCategoryId(categoryId);
    }

    public List<FoodItem> getAvailableFoodItems() {
        return foodItemRepository.findByStatus(FoodStatus.AVAILABLE);
    }

    public List<FoodItem> searchFoodItems(String name) {
        return foodItemRepository.findByNameContainingIgnoreCase(name);
    }

    public FoodItem updateFoodItem(Long id, FoodItemRequest request) {
        FoodItem foodItem = getFoodItemById(id);
        Category category = categoryService.getCategoryById(request.getCategoryId());
        foodItem.setName(request.getName());
        foodItem.setDescription(request.getDescription());
        foodItem.setPrice(request.getPrice());
        foodItem.setImageUrl(request.getImageUrl());
        foodItem.setStatus(request.getStatus());
        foodItem.setCategory(category);
        logger.info("Food item updated: {}", id);
        return foodItemRepository.save(foodItem);
    }

    public String deleteFoodItem(Long id) {
        getFoodItemById(id);
        foodItemRepository.deleteById(id);
        logger.info("Food item deleted: {}", id);
        return "Food item deleted successfully!";
    }
}