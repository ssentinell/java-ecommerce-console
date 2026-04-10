package com.moderntech.ecommerce.models;

import com.moderntech.ecommerce.enums.ProductCategory;

public record Product(
        String id,
        String name,
        ProductCategory category,
        double price,
        int stock
) {
    @Override
    public String toString() {
        return String.format("[%s] %s | category=%s | price=%.2f | stock=%d",
                id, name, category, price, stock);
    }
}
