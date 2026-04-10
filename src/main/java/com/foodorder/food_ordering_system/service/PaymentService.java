package com.foodorder.food_ordering_system.service;

import com.foodorder.food_ordering_system.dto.PaymentRequest;
import com.foodorder.food_ordering_system.entity.*;
import com.foodorder.food_ordering_system.enums.OrderStatus;
import com.foodorder.food_ordering_system.enums.PaymentStatus;
import com.foodorder.food_ordering_system.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private static final Logger logger = LoggerFactory.getLogger(PaymentService.class);
    private final PaymentRepository paymentRepository;
    private final OrderService orderService;

    public Payment processPayment(PaymentRequest request) {

        Order order = orderService.getOrderById(request.getOrderId());

        // Check if payment already exists for this order
        if (paymentRepository.findByOrderId(order.getId()).isPresent()) {
            throw new RuntimeException("Payment already processed for order: " + order.getId());
        }

        // Simulate payment processing
        Payment payment = Payment.builder()
                .order(order)
                .amount(order.getTotalAmount())
                .paymentMethod(request.getPaymentMethod())
                .status(PaymentStatus.COMPLETED)
                .paidAt(LocalDateTime.now())
                .build();

        // Update order status to PREPARING after successful payment
        orderService.updateOrderStatus(order.getId(), OrderStatus.PREPARING);

        logger.info("Payment processed for order: {}", order.getId());
        return paymentRepository.save(payment);
    }

    public Payment getPaymentByOrderId(Long orderId) {
        return paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found for order: " + orderId));
    }
}