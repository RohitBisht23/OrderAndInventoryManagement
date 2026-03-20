package com.OrderManagementSystem.demo.entities;

public class UPIPaymentMode implements  PaymentMode{

    @Override
    public boolean makePayment() {
        return true;
    }
}
