package com.example.commerce;

import java.util.ArrayList;
import java.util.List;

public class CommerceSystem {
    private final List<Category> menuNames = new ArrayList<>();

    public CommerceSystem() { //메뉴 추가 하면 리스트에 저장
        final Category electronics = new Category("전자제품");
        electronics.addProduct(new Product("아이폰", 100000000));
        electronics.addProduct(new Product("갤럭시", 100000));

        final Category clothes = new Category("의류");
        clothes.addProduct(new Product("신발", 10));
        clothes.addProduct(new Product("양말", 5));

        final Category food = new Category("음식");
        food.addProduct(new Product("짜장면", 8000));
        food.addProduct(new Product("짬뽕", 9000));

        menuNames.add(electronics);
        menuNames.add(clothes);
        menuNames.add(food);
    }

    public void printMenu() { //메인 메뉴 리스트 출력
        System.out.println("==메인 메뉴==");
        for (int i = 0; i < menuNames.size(); i++) {
            System.out.println((i + 1) + ": " + menuNames.get(i).getCategoryName());
        }
        System.out.print("0: 종료\n===========\n선택: ");
    }

    public Category getCategory(int menuNum) {
        if (menuNum > 0 && menuNum <= menuNames.size()) {
            return menuNames.get(menuNum - 1);
        } else {
            throw new IllegalArgumentException("없는메뉴");
        }

    }
}
