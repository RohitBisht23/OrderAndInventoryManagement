package com.OrderManagementSystem.demo.entities;

public class CashPaymentMode implements  PaymentMode{
    @Override
    public boolean makePayment() {
        return true;
    }
}
