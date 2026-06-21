package com.example.commerce;

public class Customer {
    private String name;
    private String email;
    private int phoneNum;
    private int amount;
    private String rank;

    public Customer(String name, String email, int phoneNum, int amount, String rank) {
        this.name = name;
        this.email = email;
        this.phoneNum = phoneNum;
        this.amount = amount;
        this.rank = rank;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getPhoneNum() {
        return phoneNum;
    }

    public int getAmount() {
        return amount;
    }

    public String getRank() {
        return rank;
    }
}
