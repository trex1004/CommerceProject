package com.example.commerce;


import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Category> addCategory = new ArrayList<>(); //카테고리 객체들을 밤을 빈 리스트 인스턴스화
        CommerceSystem cs = new CommerceSystem(addCategory); //커머스시스템 인스턴스화, 방금 받은 카테고리 리스트 생성자 인자로 전달
        View view = new View(); //입출력 로직들을 스타트 메서드에 전달하기 위해 인스턴스화 (입출력을 대부분 전달)

        final Category electronics = new Category("전자제품"); //카테고리 생성
        electronics.addProduct(new Product("아이폰", 100000000, "비쌈", 0)); //품목 생성 및 해당 카테고리 리스트에 추가
        electronics.addProduct(new Product("갤럭시", 100000, "쌈", 2));

        final Category clothes = new Category("의류");
        clothes.addProduct(new Product("신발", 20000, "나이키", 0));
        clothes.addProduct(new Product("양말", 500, "무신사", 1));

        final Category food = new Category("음식");
        food.addProduct(new Product("짜장면", 8000, "만리장성", 10));
        food.addProduct(new Product("짬뽕", 9000, "천리장성", 2));

        addCategory.add(electronics); //생성한 카테고리와 그 안에 품목을 채워 addCategory리스트에 추가
        addCategory.add(clothes);
        addCategory.add(food);


        cs.start(view);//메인 메인 출력 commerceSystem객체의 start메서드 호출 및 view객체 전달


    }
}

