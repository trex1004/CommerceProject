package com.example.commerce;

import java.util.ArrayList;
import java.util.List;

public class Admin {
    private final List<Customer> customers = new ArrayList<>();

    public Admin() {
        Customer c1 = new Customer("장준혁", "trexs1004@gmail.com", 01010041004, 500000, "Diamond");
        Customer c2 = new Customer("티라노", "trexs1004@gmail.com", 01010041004, 5000000, "Gold");
        Customer c3 = new Customer("게이치", "게이치1004@gmail.com", 01010041004, 10000, "Silver");
        Customer c4 = new Customer("토푸리아", "토푸리아1004@gmail.com", 01010041004, 50000, "Bronze");

        customers.add(c1);
        customers.add(c2);
        customers.add(c3);
        customers.add(c4);
    }

    public void printCustomers() {
        System.out.println("회원목록");
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            System.out.println((i + 1) + ". " + c.getName() + " | 이메일: " + c.getEmail() + "원 | 연락처: " + c.getPhoneNum() + " | 자금: " + c.getAmount() + " 등급: " + c.getRank());
        }
    }


}
