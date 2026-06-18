package com.example.commerce;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CommerceSystem {
    private List<Category> menuNames = new ArrayList<>();

    public CommerceSystem() { //메뉴 추가 하면 리스트에 저장
        Category electronics = new Category("전자제품");
        electronics.addProduct(new Product("아이폰", 100000000));
        electronics.addProduct(new Product("갤럭시", 100000));

        Category clothes = new Category("의류");
        clothes.addProduct(new Product("신발", 10));
        clothes.addProduct(new Product("양말", 5));

        Category food = new Category("음식");
        food.addProduct(new Product("짜장면", 8000));
        food.addProduct(new Product("짬뽕", 9000));

        menuNames.add(electronics);
        menuNames.add(clothes);
        menuNames.add(food);
    }

    public void printmenu() { //메인 메뉴 리스트 출력
        System.out.println("==메인 메뉴==");
        for (int i = 0; i < menuNames.size(); i++) {
            System.out.println((i + 1) + ": " + menuNames.get(i).getCategoryName());
        }
        System.out.print("0: 종료\n===========\n선택: ");
    }

    public boolean menuFn(int menuNum, Scanner sc) { //메뉴선택 번호 받고 해당 기능 수행
        if (menuNum == 0) {
            System.out.println("프로그램을 종료합니다.");
            return false;
        } else if (menuNum > 0 && menuNum <= menuNames.size()) {  //선택한 메뉴 있는지 확인 후 해당 메뉴로 넘어 갈 준비
            Category selectedMenu = menuNames.get(menuNum - 1);

            boolean inCategory = true;
            while (inCategory) {
                selectedMenu.printProducts();
                int choice = sc.nextInt();
                inCategory = selectedMenu.productChoice(choice);
            }


            return true;
        } else { //추 후에 예외처리로 수정예정
            System.out.println("잘못된 선택입니다.");
            return true;
        }
    }

}
