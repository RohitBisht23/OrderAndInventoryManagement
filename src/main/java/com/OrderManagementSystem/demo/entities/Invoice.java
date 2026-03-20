package com.OrderManagementSystem.demo.entities;

public class Invoice {
    double totalItemPrice;
    double totalTax;
    double finalPrice;

    public void generateInvoice(Order order) {

        //This will compute and update the above details
        totalTax = 20;
        totalItemPrice = 300;
        finalPrice = totalItemPrice + totalTax;
    }
}
