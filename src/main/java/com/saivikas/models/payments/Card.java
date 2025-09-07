package com.saivikas.models.payments;

import com.saivikas.enums.PaymentStatus;
import com.saivikas.interfaces.Payment;

public class Card extends Payment {
    @Override
    public PaymentStatus pay(double amount) {
        //TODO actual implementation
        System.out.println("Payment Success ::::: amount deducted" + amount);
        return PaymentStatus.SUCCESS;
    }
}
