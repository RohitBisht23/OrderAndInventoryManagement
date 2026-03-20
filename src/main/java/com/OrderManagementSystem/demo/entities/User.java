package com.OrderManagementSystem.demo.entities;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class User {
    int userId;
    String name;
    Cart userCartDetails;
    Address address;
    List<Integer> orderIds;

    public User() {
        this.userCartDetails = new Cart();
        orderIds = new ArrayList<>();
    }

    //Get Cart
    public Cart viewCart() {
        return userCartDetails;
    }
}
