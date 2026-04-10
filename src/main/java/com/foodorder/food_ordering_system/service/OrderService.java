package com.foodorder.food_ordering_system.service;

import com.foodorder.food_ordering_system.dto.OrderRequest;
import com.foodorder.food_ordering_system.entity.*;
import com.foodorder.food_ordering_system.enums.OrderStatus;
import com.foodorder.food_ordering_system.repository.*;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final FoodItemService foodItemService;

    public Order placeOrder(Long userId, OrderRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        // Build order items and calculate total
        List<OrderItem> orderItems = request.getItems().stream().map(itemReq -> {
            FoodItem foodItem = foodItemService.getFoodItemById(itemReq.getFoodItemId());
            return OrderItem.builder()
                    .foodItem(foodItem)
                    .quantity(itemReq.getQuantity())
                    .price(foodItem.getPrice() * itemReq.getQuantity())
                    .build();
        }).collect(Collectors.toList());

        Double totalAmount = orderItems.stream()
                .mapToDouble(OrderItem::getPrice)
                .sum();

        // Build and save order
        Order order = Order.builder()
                .user(user)
                .status(OrderStatus.PLACED)
                .totalAmount(totalAmount)
                .orderItems(orderItems)
                .build();

        // Link each order item back to the order
        Order savedOrder = orderRepository.save(order);
        orderItems.forEach(item -> item.setOrder(savedOrder));
        orderRepository.save(savedOrder);

        logger.info("Order placed for user: {}, total: {}", userId, totalAmount);
        return savedOrder;
    }

    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));
    }

    public Order updateOrderStatus(Long orderId, OrderStatus status) {
        Order order = getOrderById(orderId);
        order.setStatus(status);
        logger.info("Order {} status updated to: {}", orderId, status);
        return orderRepository.save(order);
    }
}