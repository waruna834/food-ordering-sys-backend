package com.foodorder.food_ordering_system.controller;

import com.foodorder.food_ordering_system.dto.CartItemRequest;
import com.foodorder.food_ordering_system.dto.UpdateCartItemRequest;
import com.foodorder.food_ordering_system.entity.Cart;
import com.foodorder.food_ordering_system.entity.User;
import com.foodorder.food_ordering_system.service.CartService;
import com.foodorder.food_ordering_system.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;
    private final UserService userService;

    // Helper to get logged-in user's ID from JWT
    private Long getLoggedInUserId(UserDetails userDetails) {
        User user = userService.getUserByEmail(userDetails.getUsername());
        return user.getId();
    }

    // GET /api/cart — Get current user's cart
    @GetMapping
    public ResponseEntity<Cart> getMyCart(
            @AuthenticationPrincipal UserDetails userDetails) {
        Long userId = getLoggedInUserId(userDetails);
        return ResponseEntity.ok(cartService.getCartByUserId(userId));
    }

    // POST /api/cart/add — Add item to cart
    @PostMapping("/add")
    public ResponseEntity<Cart> addItemToCart(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody CartItemRequest request) {
        Long userId = getLoggedInUserId(userDetails);
        return ResponseEntity.ok(cartService.addItemToCart(userId, request));
    }

    // PUT /api/cart/update/{cartItemId} — Update item quantity
    @PutMapping("/update/{cartItemId}")
    public ResponseEntity<Cart> updateItemQuantity(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long cartItemId,
            @Valid @RequestBody UpdateCartItemRequest request) {
        Long userId = getLoggedInUserId(userDetails);
        return ResponseEntity.ok(cartService.updateItemQuantity(userId, cartItemId, request.getQuantity()));
    }

    // DELETE /api/cart/remove/{cartItemId} — Remove item from cart
    @DeleteMapping("/remove/{cartItemId}")
    public ResponseEntity<Cart> removeItemFromCart(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long cartItemId) {
        Long userId = getLoggedInUserId(userDetails);
        return ResponseEntity.ok(cartService.removeItemFromCart(userId, cartItemId));
    }

    // DELETE /api/cart/clear — Clear entire cart
    @DeleteMapping("/clear")
    public ResponseEntity<Cart> clearCart(
            @AuthenticationPrincipal UserDetails userDetails) {
        Long userId = getLoggedInUserId(userDetails);
        return ResponseEntity.ok(cartService.clearCart(userId));
    }
}