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

    public void addCustomer(Customer customer) { //외부에서 새로운 고객정보 추가하드 메서드
        this.customers.add(customer);
        System.out.println("추가 완료");

    }
    public void removeCustomer(int index) { // 장부에서 정수를 받아 회원을 지우는 메서드
        if (index <= 0 || index > customers.size()) { //입력한 번호가 등록된 회원 번호를 벗어났는지 검증
            System.out.println("없는 회원정보입니다.");
            return; //잘못 입력했으면 메서드 종료
        }
        this.customers.remove(index - 1); //검증 후 리스트에서 제거
        System.out.println("회원 삭제 완료");
    }


}
