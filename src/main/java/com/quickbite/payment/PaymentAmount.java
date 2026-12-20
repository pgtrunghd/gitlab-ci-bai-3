package com.quickbite.payment;

import java.math.BigDecimal;

public final class PaymentAmount {
    private PaymentAmount() {}

    public static BigDecimal validate(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Payment amount must be positive");
        }
        return amount;
    }
}
