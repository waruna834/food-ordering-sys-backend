package com.foodorder.food_ordering_system.service;

import com.foodorder.food_ordering_system.dto.CartItemRequest;
import com.foodorder.food_ordering_system.entity.*;
import com.foodorder.food_ordering_system.exception.ResourceNotFoundException;
import com.foodorder.food_ordering_system.exception.UnauthorizedException;
import com.foodorder.food_ordering_system.repository.*;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private static final Logger logger = LoggerFactory.getLogger(CartService.class);
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final FoodItemService foodItemService;
    private final UserRepository userRepository;

    // Get cart by user ID
    public Cart getCartByUserId(Long userId) {
        return cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user: " + userId));
    }

    // Add item to cart
    public Cart addItemToCart(Long userId, CartItemRequest request) {
        Cart cart = getCartByUserId(userId);
        FoodItem foodItem = foodItemService.getFoodItemById(request.getFoodItemId());

        // Check if item already in cart — if yes, increase quantity
        Optional<CartItem> existingItem = cartItemRepository
                .findByCartIdAndFoodItemId(cart.getId(), foodItem.getId());

        if (existingItem.isPresent()) {
            CartItem cartItem = existingItem.get();
            cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());
            cartItemRepository.save(cartItem);
        } else {
            CartItem cartItem = CartItem.builder()
                    .cart(cart)
                    .foodItem(foodItem)
                    .quantity(request.getQuantity())
                    .build();
            cartItemRepository.save(cartItem);
        }

        logger.info("Item added to cart for user: {}", userId);
        return getCartByUserId(userId);
    }

    // Update item quantity in cart
    public Cart updateItemQuantity(Long userId, Long cartItemId, Integer quantity) {
        Cart cart = getCartByUserId(userId);
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found: " + cartItemId));

        if (!cartItem.getCart().getId().equals(cart.getId())) {
            throw new UnauthorizedException("Cart item does not belong to this user");
        }

        if (quantity <= 0) {
            cartItemRepository.deleteById(cartItemId);
        } else {
            cartItem.setQuantity(quantity);
            cartItemRepository.save(cartItem);
        }

        logger.info("Item quantity updated for user: {}", userId);
        return getCartByUserId(userId);
    }

    // Remove item from cart
    public Cart removeItemFromCart(Long userId, Long cartItemId) {
        Cart cart = getCartByUserId(userId);
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found: " + cartItemId));

        // Make sure the item belongs to this user's cart
        if (!cartItem.getCart().getId().equals(cart.getId())) {
            throw new UnauthorizedException("Cart item does not belong to this user");
        }

        cartItemRepository.deleteById(cartItemId);
        logger.info("Item removed from cart for user: {}", userId);
        return getCartByUserId(userId);
    }

    // Clear entire cart
    public Cart clearCart(Long userId) {
        Cart cart = getCartByUserId(userId);
        cart.getCartItems().clear();
        logger.info("Cart cleared for user: {}", userId);
        return cartRepository.save(cart);
    }
}