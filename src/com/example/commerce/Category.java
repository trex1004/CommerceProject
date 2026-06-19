package com.example.commerce;

import java.util.ArrayList;
import java.util.List;

public class Category {
    private final String categoryName;
    private final List<Product> products = new ArrayList<>();

    public Category(String categoryName) {
        this.categoryName = categoryName;
    }

    public void addProduct(Product product) {
        this.products.add(product);
    }

    public String getCategoryName() {
        return categoryName;
    }

    public List<Product> getProducts() {
        return products;
    }

    public Product getProduct(int productNum) {
        if (productNum > 0 && productNum <= products.size()) {
            return products.get(productNum - 1);
        }
        throw new IllegalArgumentException();
    }

}
