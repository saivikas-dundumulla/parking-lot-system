package com.saivikas.interfaces;

import com.saivikas.enums.PaymentStatus;

public abstract class PaymentProcessor {
    public PaymentStatus processPayment(double amount, Payment payment) {
        return payment.pay(amount);
    }
}
