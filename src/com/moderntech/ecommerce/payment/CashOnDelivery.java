package com.moderntech.ecommerce.payment;

public final class CashOnDelivery implements PaymentMethod {
    private final String deliveryAddress;

    public CashOnDelivery(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }
    @Override
    public String describe() {
        return "Cash On Delivery {address='" + deliveryAddress + "'}";
    }
}
