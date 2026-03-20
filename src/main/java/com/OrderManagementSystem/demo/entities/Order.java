package com.OrderManagementSystem.demo.entities;


import com.OrderManagementSystem.demo.enums.OrderStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;


@Getter
@Setter
public class Order {
    int orderId;
    User user;
    Address deliveryAddress;
    Map<Integer, Integer> productCategoryIdVSCountMap;
    Warehouse warehouse;
    Invoice invoice;
    OrderStatus orderStatus;
    Payment payment;

    public Order(User user, Warehouse warehouse) {
        this.user = user;
        this.warehouse = warehouse;
        this.productCategoryIdVSCountMap = user.getUserCartDetails().getCartItem();
        this.deliveryAddress = user.getAddress();
        invoice = new Invoice();
        invoice.generateInvoice(this);
    }


    public void checkout() {
        //1-> Update inventory
        warehouse.removeItemFromInventory(productCategoryIdVSCountMap);

        //2-> Make a payment
        boolean isPaymentSuccess = makePayment(new UPIPaymentMode());

        //3-> Make cart empty
        if(isPaymentSuccess) {
            user.getUserCartDetails().emptyCart();
        } else {
            warehouse.addItemToInventory(productCategoryIdVSCountMap);
        }
    }

    private boolean makePayment(PaymentMode paymentMode) {
        payment = new Payment(paymentMode);
        return payment.makePayment();
    }

    public void generateInvoice() {
        invoice.generateInvoice(this);
    }


}
