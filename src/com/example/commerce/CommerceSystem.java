package com.example.commerce;

import java.util.ArrayList;
import java.util.List;

public class CommerceSystem {
    private final List<Category> menuNames = new ArrayList<>();

    public CommerceSystem() { //메뉴 추가 하면 리스트에 저장
        final Category electronics = new Category("전자제품");
        electronics.addProduct(new Product("아이폰", 100000000,"비쌈", 0));
        electronics.addProduct(new Product("갤럭시", 100000,"쌈", 2));

        final Category clothes = new Category("의류");
        clothes.addProduct(new Product("신발", 20000,"나이키", 0));
        clothes.addProduct(new Product("양말", 500, "무신사", 1));

        final Category food = new Category("음식");
        food.addProduct(new Product("짜장면", 8000,"만리장성",10));
        food.addProduct(new Product("짬뽕", 9000,"천리장성",2));

        menuNames.add(electronics);
        menuNames.add(clothes);
        menuNames.add(food);
    }

    public List<Category> getMenuNames() {
        return menuNames;
    }

    public Category getCategory(int menuNum) {
        if (menuNum > 0 && menuNum <= menuNames.size()) {
            return menuNames.get(menuNum - 1);
        } else {
            throw new IllegalArgumentException("없는메뉴");
        }

    }
}
