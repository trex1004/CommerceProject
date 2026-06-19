package com.example.commerce;

import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        CommerceSystem cs = new CommerceSystem();
        View view = new View();

        boolean running = true;

        while (running) {
            try {
                int menuNum = view.mainManu(cs); //메인메뉴 출력 ,입력
                if (menuNum == 0) return;

                Category selected = cs.getCategory(menuNum); //입력한 번호로 카테고리 선택
                boolean inCategory = true;

                while (inCategory) {
                    int productNum = view.categoryMenu(selected); //선택한 카테고리의 품목 출력

                    if (productNum == 0) {
                        inCategory = false;
                        continue;
                    }

                    Product p = selected.getProduct(productNum);
                    view.productCart(p);
                }

            } catch (IllegalArgumentException e) { //메뉴판 및 해당 품목 범위초과 입력시 예외처리
                System.out.println("없는 메뉴 입니다.");

            } catch (InputMismatchException e) { //정수가 아닌 다른 타입을 입력했을때 예외처리
                System.out.println("정수만 입력하세요.");
                view.clearBuffer();

            }
        }
    }


}