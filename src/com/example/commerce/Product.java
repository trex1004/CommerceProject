package com.example.commerce;

public class Product {
    private String name;
    private int price;
    private String detail;
    private int stock;

    Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

}
