package com.foodorder.food_ordering_system.dto;

import com.foodorder.food_ordering_system.enums.FoodStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class FoodItemRequest {

    @NotBlank(message = "Food name is required")
    private String name;

    private String description;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private Double price;

    private String imageUrl;

    @NotNull(message = "Status is required")
    private FoodStatus status;

    @NotNull(message = "Category ID is required")
    private Long categoryId;
}