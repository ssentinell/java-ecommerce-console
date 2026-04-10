package com.moderntech.ecommerce.models;

import com.moderntech.ecommerce.enums.OrderStatus;
import com.moderntech.ecommerce.payment.PaymentStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private final String orderId;
    private final Customer customer;
    private final List<OrderItem> items;
    private final double totalAmount;
    private OrderStatus status;
    private PaymentStatus paymentStatus;

    public Order(String orderId, Customer customer, List<OrderItem> items, double totalAmount) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>(items);
        this.totalAmount = totalAmount;
        this.status = OrderStatus.PENDING;
        this.paymentStatus = PaymentStatus.PENDING;
    }

    public static Order checkout(String orderId, Customer customer, ShoppingCart cart) {
        if (cart.isEmpty()) {
            throw new IllegalStateException("Cannot checkout an empty cart.");
        }

        List<OrderItem> orderItems = cart.getItems().stream()
                .map(item -> new OrderItem(
                        item.product().id(),
                        item.product().name(),
                        item.product().price(),
                        item.quantity()))
                .toList();

        return new Order(orderId, customer, orderItems, cart.getTotalWithVat());
    }

    public void updateStatus(OrderStatus newStatus) {
        System.out.printf("Order %s status: %s -> %s%n", orderId, status, newStatus);
        this.status = newStatus;
    }

    public void updatePaymentStatus(PaymentStatus paymentStatus) {
        System.out.printf("Order %s payment status: %s -> %s%n", orderId, this.paymentStatus, paymentStatus);
        this.paymentStatus = paymentStatus;
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void printDetails() {
        System.out.println("\n=== ORDER DETAILS ===");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getFullName());
        for (OrderItem item : items) {
            System.out.printf("- %s x%d = %.2f%n", item.productName(), item.quantity(), item.lineTotal());
        }
        System.out.printf("Total amount: %.2f%n", totalAmount);
        System.out.println("Order status: " + status);
        System.out.println("Payment status: " + paymentStatus);
    }
}
