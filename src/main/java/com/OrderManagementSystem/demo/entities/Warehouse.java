package com.OrderManagementSystem.demo.entities;

import java.util.Map;

public class Warehouse {
    Inventory inventory;
    Address warehouseAddress;

    public void removeItemFromInventory(Map<Integer, Integer>productCategoryAndCountMap) {
        //It will update the item in the inventory based upon product category
        inventory.removeItem(productCategoryAndCountMap);
    }

    public void addItemToInventory(Map<Integer, Integer> productCategoryAndCountMap) {
        //It will update the item in the inventory based upon product category
    }
}
