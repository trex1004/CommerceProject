package com.example.commerce;

import java.util.ArrayList;
import java.util.List;

public class Category {
    private String categoryName;
    private List<Product> products = new ArrayList<>();

    public Category(String categoryName) {
        this.categoryName = categoryName;
    }


    public void addProduct(Product product) {
        this.products.add(product);
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void printProducts() {

        if (products.isEmpty()) {
            System.out.println("등록된 상품이 없습니다.");
            return;
        }
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            System.out.println((i + 1) + ". " + p.getName() + " | 가격: " + p.getPrice() + "원 | 설명: " + p.getDetail() + " | 재고: " + p.getStock() + "개");
        }

        System.out.println("0. 뒤로가기 (메인 메뉴로 이동)");
        System.out.println("=================================");
        System.out.print("선택: ");
    }

    public boolean processChoice(int choice) {
        if (choice == 0) {
            System.out.println("메인 메뉴로 돌아갑니다.");
            return false;
        } else {
            System.out.println("잘못된 입력입니다. (현재는 0번 뒤로가기만 가능)");
            return true;
        }
    }
}
