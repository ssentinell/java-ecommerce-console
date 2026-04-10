package com.moderntech.ecommerce.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShoppingCart {
    private static final double VAT_RATE = 0.12;
    private final List<CartItem> items = new ArrayList<>();

    public void addProduct(Product product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        if (quantity > product.stock()) {
            throw new IllegalArgumentException("Not enough stock for product: " + product.name());
        }

        for (int i = 0; i < items.size(); i++) {
            CartItem existing = items.get(i);
            if (existing.product().id().equals(product.id())) {
                int newQuantity = existing.quantity() + quantity;
                if (newQuantity > product.stock()) {
                    throw new IllegalArgumentException("Combined quantity exceeds stock for: " + product.name());
                }
                items.set(i, new CartItem(product, newQuantity));
                return;
            }
        }
        items.add(new CartItem(product, quantity));
    }

    public void removeProduct(String productId) {
        items.removeIf(item -> item.product().id().equals(productId));
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double getSubtotal() {
        return items.stream().mapToDouble(CartItem::lineTotal).sum();
    }

    public double getVatAmount() {
        return getSubtotal() * VAT_RATE;
    }

    public double getTotalWithVat() {
        return getSubtotal() + getVatAmount();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }

    public void printCart() {
        System.out.println("\n=== SHOPPING CART ===");
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        for (CartItem item : items) {
            System.out.printf("- %s x%d = %.2f%n",
                    item.product().name(), item.quantity(), item.lineTotal());
        }
        System.out.printf("Subtotal: %.2f%n", getSubtotal());
        System.out.printf("VAT (12%%): %.2f%n", getVatAmount());
        System.out.printf("Total with VAT: %.2f%n", getTotalWithVat());
    }
}
