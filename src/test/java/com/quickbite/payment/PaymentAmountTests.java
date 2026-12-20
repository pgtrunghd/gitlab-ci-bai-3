package com.quickbite.payment;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaymentAmountTests {
    @Test
    void acceptsPositiveAmountWithoutLosingPrecision() {
        assertEquals(new BigDecimal("10.01"),
                PaymentAmount.validate(new BigDecimal("10.01")));
    }

    @Test
    void rejectsZero() {
        assertThrows(IllegalArgumentException.class,
                () -> PaymentAmount.validate(BigDecimal.ZERO));
    }

    @Test
    void rejectsNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> PaymentAmount.validate(new BigDecimal("-1.00")));
    }

    @Test
    void rejectsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> PaymentAmount.validate(null));
    }
}
