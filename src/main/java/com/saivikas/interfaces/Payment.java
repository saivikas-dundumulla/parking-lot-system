package com.saivikas.interfaces;

import com.saivikas.enums.PaymentStatus;

public abstract class Payment {
    public abstract PaymentStatus pay(double amount);
}
