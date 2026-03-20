package com.OrderManagementSystem.demo.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Address {
    int pinCode;
    String city;
    String state;

    public Address(int pinCode, String city, String state) {
        this.pinCode = pinCode;
        this.state = state;
        this.city = city;
    }
}
