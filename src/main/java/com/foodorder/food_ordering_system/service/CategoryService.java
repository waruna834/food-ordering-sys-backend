package com.foodorder.food_ordering_system.service;

import com.foodorder.food_ordering_system.dto.CategoryRequest;
import com.foodorder.food_ordering_system.entity.Category;
import com.foodorder.food_ordering_system.exception.DuplicateResourceException;
import com.foodorder.food_ordering_system.exception.ResourceNotFoundException;
import com.foodorder.food_ordering_system.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private static final Logger logger = LoggerFactory.getLogger(CategoryService.class);
    private final CategoryRepository categoryRepository;

    public Category createCategory(CategoryRequest request) {
        if (categoryRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Category already exists: " + request.getName());
        }
        Category category = Category.builder()
                .name(request.getName())
                .build();
        logger.info("Category created: {}", request.getName());
        return categoryRepository.save(category);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }

    public Category updateCategory(Long id, CategoryRequest request) {
        Category category = getCategoryById(id);
        category.setName(request.getName());
        logger.info("Category updated: {}", id);
        return categoryRepository.save(category);
    }

    public String deleteCategory(Long id) {
        getCategoryById(id);
        categoryRepository.deleteById(id);
        logger.info("Category deleted: {}", id);
        return "Category deleted successfully!";
    }
}