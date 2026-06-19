package com.example.commerce;

public class Product {
    private String name;
    private int price;
    private String detail;
    private int stock;

    public Product(String name, int price, String detail, int stock) {
        this.name = name;
        this.price = price;
        this.detail = detail;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public String getDetail() {
        return detail;
    }

    public int getStock() {
        return stock;
    }
}
