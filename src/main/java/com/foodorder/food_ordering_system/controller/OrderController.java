package com.foodorder.food_ordering_system.controller;

import com.foodorder.food_ordering_system.dto.OrderRequest;
import com.foodorder.food_ordering_system.entity.Order;
import com.foodorder.food_ordering_system.entity.User;
import com.foodorder.food_ordering_system.enums.OrderStatus;
import com.foodorder.food_ordering_system.service.OrderService;
import com.foodorder.food_ordering_system.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;

    private Long getLoggedInUserId(UserDetails userDetails) {
        User user = userService.getUserByEmail(userDetails.getUsername());
        return user.getId();
    }

    // POST /api/orders — Place a new order
    @PostMapping
    public ResponseEntity<Order> placeOrder(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody OrderRequest request) {
        Long userId = getLoggedInUserId(userDetails);
        return ResponseEntity.ok(orderService.placeOrder(userId, request));
    }

    // GET /api/orders/my — Get logged-in user's orders
    @GetMapping("/my")
    public ResponseEntity<List<Order>> getMyOrders(
            @AuthenticationPrincipal UserDetails userDetails) {
        Long userId = getLoggedInUserId(userDetails);
        return ResponseEntity.ok(orderService.getOrdersByUser(userId));
    }

    // GET /api/orders — Get all orders — ADMIN only
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // GET /api/orders/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    // PUT /api/orders/{id}/status — Update order status — ADMIN only
    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Order> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {
        return ResponseEntity.ok(orderService.updateOrderStatus(id, status));
    }
}