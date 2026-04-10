package com.moderntech.ecommerce.payment;

import com.moderntech.ecommerce.models.Order;

public class WildberriesPayment implements Payment {
    @Override
    public PaymentStatus pay(Order order, PaymentMethod paymentMethod) {
        System.out.println("\n[Wildberries] Starting payment for order: " + order.getOrderId());
        System.out.println("[Wildberries] Method: " + paymentMethod.describe());
        System.out.printf("[Wildberries] Amount: %.2f%n", order.getTotalAmount());
        System.out.println("[Wildberries] Payment processed successfully.");
        return PaymentStatus.SUCCESS;
    }
}
