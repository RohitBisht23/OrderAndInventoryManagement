package com.OrderManagementSystem.demo.entities;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    Map<Integer, Integer> productCategoryIdvsCountMap;

    public Cart() {
        productCategoryIdvsCountMap = new HashMap<>();
    }

    public void removeFromCart(int productCategoryId, int count) {
        if(productCategoryIdvsCountMap.containsKey(productCategoryId)) {
            int noOfItemInCart = productCategoryIdvsCountMap.get(productCategoryId);
            if(count - noOfItemInCart == 0) {
                productCategoryIdvsCountMap.remove(productCategoryId);
            } else {
                productCategoryIdvsCountMap.put(productCategoryId, noOfItemInCart - count);
            }
        }
    }

    public void addToCart(int productCategoryId, int count) {
        if (productCategoryIdvsCountMap.containsKey(productCategoryId)) {
            productCategoryIdvsCountMap.compute(productCategoryId, (k, noOfItemInCart) -> noOfItemInCart + count);
        } else {
            productCategoryIdvsCountMap.put(productCategoryId, count);
        }
    }

    //Empty cart
    public void emptyCart() {
        productCategoryIdvsCountMap = new HashMap<>();
    }

    //View cart
    public Map<Integer, Integer> getCartItem() {
        return productCategoryIdvsCountMap;
    }
}
