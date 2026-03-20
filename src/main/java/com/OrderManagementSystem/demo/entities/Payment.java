package com.OrderManagementSystem.demo.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Payment {
    PaymentMode paymentMode;

    Payment(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }

    public  boolean makePayment() {
        return paymentMode.makePayment();
    }
}
