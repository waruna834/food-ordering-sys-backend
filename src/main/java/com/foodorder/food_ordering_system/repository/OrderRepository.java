package com.foodorder.food_ordering_system.repository;

import com.foodorder.food_ordering_system.entity.Order;
import com.foodorder.food_ordering_system.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Get all orders placed by a specific user
    List<Order> findByUserId(Long userId);

    // Get all orders by status (e.g. all PLACED orders for admin)
    List<Order> findByStatus(OrderStatus status);
}