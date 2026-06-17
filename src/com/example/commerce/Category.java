package com.example.commerce;

import java.util.ArrayList;

public class Category {
    private String categoryName;
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        this.products.add(product);
    }

    public String getCategoryName() {
        return categoryName;
    }
}
