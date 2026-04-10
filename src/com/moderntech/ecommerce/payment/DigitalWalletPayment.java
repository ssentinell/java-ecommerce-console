package com.moderntech.ecommerce.payment;

public final class DigitalWalletPayment implements PaymentMethod {
    private final String walletProvider;
    private final String walletId;

    public DigitalWalletPayment(String walletProvider, String walletId) {
        this.walletProvider = walletProvider;
        this.walletId = walletId;
    }

    @Override
    public String describe() {
        return "Digital Wallet {provider='" + walletProvider + "', walletId='" + walletId + "'}";
    }
}
