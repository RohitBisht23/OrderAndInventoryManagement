package com.OrderManagementSystem.demo.entities;


import lombok.Getter;
import lombok.Setter;
import org.aspectj.weaver.ast.Or;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Setter
@Getter
public class OrderController {
    List<Order> orderList;
    Map<Integer, List<Order>> userIdVSOrders;

    OrderController() {
        orderList = new ArrayList<>();
        userIdVSOrders = new HashMap<>();
    }

    //Create order
    public Order createNewOrder(User user, Warehouse warehouse) {
        Order order = new Order(user, warehouse);
        orderList.add(order);

        List<Order> userOrders;
        if (userIdVSOrders.containsKey(user.userId)) {
            userOrders = userIdVSOrders.get(user.userId);
        } else {
            userOrders = new ArrayList<>();
        }
        userOrders.add(order);
        userIdVSOrders.put(user.userId, userOrders);
        return order;
    }

    //remove order
    public void removeOrder(Order order){

        //remove order capability goes here
    }

    public List<Order> getOrderByCustomerId(int userId){
        return null;
    }

    public Order getOrderByOrderId(int orderId){
        return null;
    }


}
