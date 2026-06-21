package com.example.commerce;


import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Category> addCategory = new ArrayList<>();

        final Category electronics = new Category("전자제품");
        electronics.addProduct(new Product("아이폰", 100000000, "비쌈", 0));
        electronics.addProduct(new Product("갤럭시", 100000, "쌈", 2));

        final Category clothes = new Category("의류");
        clothes.addProduct(new Product("신발", 20000, "나이키", 0));
        clothes.addProduct(new Product("양말", 500, "무신사", 1));

        final Category food = new Category("음식");
        food.addProduct(new Product("짜장면", 8000, "만리장성", 10));
        food.addProduct(new Product("짬뽕", 9000, "천리장성", 2));

        addCategory.add(electronics);
        addCategory.add(clothes);
        addCategory.add(food);

        CommerceSystem cs = new CommerceSystem(addCategory);
        View view = new View();

        cs.start(view);




    }
}

