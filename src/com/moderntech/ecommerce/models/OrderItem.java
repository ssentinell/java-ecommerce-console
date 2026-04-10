package com.moderntech.ecommerce.models;

public record OrderItem(String productId, String productName, double unitPrice, int quantity) {
    public double lineTotal() {
        return unitPrice * quantity;
    }
}
