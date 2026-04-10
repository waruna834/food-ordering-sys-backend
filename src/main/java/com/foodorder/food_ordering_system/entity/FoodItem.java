package com.foodorder.food_ordering_system.entity;

import com.foodorder.food_ordering_system.enums.FoodStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "food_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private Double price;

    private String imageUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FoodStatus status;

    // Many Food Items belong to One Category
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
}