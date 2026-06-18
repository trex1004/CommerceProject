package com.example.commerce;

public class Customer {
    private String name;
    private String email;
    private int phoneNum;
    private int amount;

    public Customer(String name, String email, int phoneNum, int amount) {
        this.name = name;
        this.email = email;
        this.phoneNum = phoneNum;
        this.amount = amount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(int phoneNum) {
        this.phoneNum = phoneNum;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
