package com.OrderManagementSystem.demo.entities;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<ProductCategory> productCategoriesList;

    public Inventory() {
        productCategoriesList = new ArrayList<>();
    }

    //add new category
    public void addCategory(int categoryId, String name, double price) {
        ProductCategory productCategory = new ProductCategory();
        productCategory.price = price;
        productCategory.categoryName = name;
        productCategory.categoryId = categoryId;
        productCategoriesList.add(productCategory);
    }


    public void addProduct(Product product, int productCategoryId) {

    }

    public void removeCategory(int count) {
        for (int i = 0; i < count; i++) {
            productCategoriesList.remove(0);
        }
    }
}
