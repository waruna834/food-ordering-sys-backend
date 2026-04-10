package com.foodorder.food_ordering_system.repository;

import com.foodorder.food_ordering_system.entity.Payment;
import com.foodorder.food_ordering_system.enums.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Find payment linked to a specific order
    Optional<Payment> findByOrderId(Long orderId);

    // Get all payments by status
    List<Payment> findByStatus(PaymentStatus status);
}