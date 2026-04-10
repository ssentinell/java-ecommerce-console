package com.moderntech.ecommerce.payment;

import com.moderntech.ecommerce.models.Order;

public class OzonPayment implements Payment {
    @Override
    public PaymentStatus pay(Order order, PaymentMethod paymentMethod) {
        System.out.println("\n[Ozon] Starting payment for order: " + order.getOrderId());
        System.out.println("[Ozon] Method: " + paymentMethod.describe());
        System.out.printf("[Ozon] Amount: %.2f%n", order.getTotalAmount());
        System.out.println("[Ozon] Payment processed successfully.");
        return PaymentStatus.SUCCESS;
    }
}
