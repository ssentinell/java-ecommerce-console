package com.moderntech.ecommerce.payment;

public final class CreditCardPayment implements PaymentMethod {
    private final String cardHolder;
    private final String maskedCardNumber;

    public CreditCardPayment(String cardHolder, String maskedCardNumber) {
        this.cardHolder = cardHolder;
        this.maskedCardNumber = maskedCardNumber;
    }

    @Override
    public String describe() {
        return "Credit Card {holder='" + cardHolder + "', card='" + maskedCardNumber + "'}";
    }
}
