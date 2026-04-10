package com.moderntech.ecommerce.main;

import com.moderntech.ecommerce.enums.OrderStatus;
import com.moderntech.ecommerce.enums.ProductCategory;
import com.moderntech.ecommerce.models.Customer;
import com.moderntech.ecommerce.models.Order;
import com.moderntech.ecommerce.models.Product;
import com.moderntech.ecommerce.models.ShoppingCart;
import com.moderntech.ecommerce.payment.CashOnDelivery;
import com.moderntech.ecommerce.payment.CreditCardPayment;
import com.moderntech.ecommerce.payment.DigitalWalletPayment;
import com.moderntech.ecommerce.payment.OzonPayment;
import com.moderntech.ecommerce.payment.Payment;
import com.moderntech.ecommerce.payment.PaymentMethod;
import com.moderntech.ecommerce.payment.PaymentStatus;
import com.moderntech.ecommerce.payment.WildberriesPayment;

import java.util.HashMap;
import java.util.Map;

public class ECommerceApp {
    public static void main(String[] args) {
        Map<String, Product> catalog = new HashMap<>();
        catalog.put("P1001", new Product("P1001", "iPhone 15", ProductCategory.SMARTPHONE, 999.99, 10));
        catalog.put("P1002", new Product("P1002", "MacBook Air M3", ProductCategory.LAPTOP, 1499.99, 5));
        catalog.put("P1003", new Product("P1003", "iPad Air", ProductCategory.TABLET, 799.99, 7));
        catalog.put("P1004", new Product("P1004", "Sony WH-1000XM5", ProductCategory.ACCESSORY, 349.99, 20));
        catalog.put("P1005", new Product("P1005", "Canon EOS R50", ProductCategory.CAMERA, 899.99, 4));

        System.out.println("=== PRODUCT CATALOG ===");
        catalog.values().forEach(System.out::println);

        Customer customer = new Customer("C001", "Egor Petrov", "egor@example.com");
        System.out.println("\n=== CUSTOMER ===");
        System.out.println(customer);

        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(catalog.get("P1001"), 1);
        cart.addProduct(catalog.get("P1004"), 2);
        cart.addProduct(catalog.get("P1003"), 1);
        cart.printCart();

        Order order = Order.checkout("ORD-2026-001", customer, cart);
        order.printDetails();
        order.updateStatus(OrderStatus.CONFIRMED);
        order.updateStatus(OrderStatus.PROCESSING);

        System.out.println("\n=== PAYMENT SCENARIO 1 ===");
        Payment ozonPayment = new OzonPayment();
        PaymentMethod cardMethod = new CreditCardPayment("Egor Petrov", "**** **** **** 4242");
        PaymentStatus status1 = ozonPayment.pay(order, cardMethod);
        order.updatePaymentStatus(status1);

        System.out.println("\n=== PAYMENT SCENARIO 2 ===");
        Payment wildberriesPayment = new WildberriesPayment();
        PaymentMethod walletMethod = new DigitalWalletPayment("YuMoney", "wallet-7788");
        PaymentStatus status2 = wildberriesPayment.pay(order, walletMethod);
        System.out.println("Scenario 2 standalone payment result: " + status2);

        System.out.println("\n=== PAYMENT SCENARIO 3 ===");
        PaymentMethod codMethod = new CashOnDelivery("Bali, Umalas, 12 Palm Street");
        PaymentStatus status3 = ozonPayment.pay(order, codMethod);
        System.out.println("Scenario 3 standalone payment result: " + status3);

        order.updateStatus(OrderStatus.SHIPPED);
        order.updateStatus(OrderStatus.DELIVERED);

        System.out.println("\n=== FINAL ORDER SUMMARY ===");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomer().getFullName());
        System.out.println("Items count: " + order.getItems().size());
        System.out.printf("Final amount: %.2f%n", order.getTotalAmount());
        System.out.println("Final order status: " + order.getStatus());
        System.out.println("Current payment status: " + order.getPaymentStatus());
        System.out.println("Three required payment scenarios were demonstrated in console output.");
    }
}
