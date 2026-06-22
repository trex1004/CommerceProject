package com.example.commerce;

import java.util.ArrayList;
import java.util.List;

public class Admin {
    private final List<Customer> customers = new ArrayList<>(); //기존 고객정보 및 추가 고객을 담을 리스트 생성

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

    public List<Customer> getCustomers() { //외부에 고객정보를 전달
        return customers;
    }

    public void addCustomer(Customer customer) { //외부에서 새로운 고객정보 추가하는 메서드
        this.customers.add(customer);
        System.out.println("추가 완료");

    }


}
