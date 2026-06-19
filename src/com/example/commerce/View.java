package com.example.commerce;

import java.util.List;
import java.util.Scanner;

public class View {
    private final Scanner sc = new Scanner(System.in);

    public int mainManu(CommerceSystem cs) {
        System.out.println("==메인 메뉴==");
        for (int i = 0; i < cs.getMenuNames().size(); i++) {
            System.out.println((i + 1) + ": " + cs.getMenuNames().get(i).getCategoryName());
        }
        System.out.print("""
                0: 종료
                ===========
                선택:
                """);
        return sc.nextInt();
    }

    public int categoryMenu(Category category) {
        List<Product> products = category.getProducts();

        System.out.println("===" + category.getCategoryName() + "===");
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            System.out.println((i + 1) + ". " + p.getName() + " | 가격: " + p.getPrice() + "원 | 설명: " + p.getDetail() + " | 재고: " + p.getStock());
        }
        System.out.print("""
                0. 메인메뉴로 이동
                ===================
                선택:
                """);
        return sc.nextInt();
    }

    public boolean productChoice(int choice) {
        if (choice == 0) {
            System.out.println("메인 메뉴로 돌아갑니다.");
            return false;
        } else {
            System.out.println("잘못된 입력입니다. (현재는 0번 뒤로가기만 가능)");
            return true;
        }
    }
    public void productCart(Product p) {
        System.out.println(p.getName()+" 상품을 장바구니에 추가 하시겠습니까?\n1: 예 |2. 아니오 \n선택: ");
        return sc.nextInt();
    }

    public void clearBuffer() { //다른 곳에서 호출 할 수 있게 버퍼삭제 로직을 객체화
        sc.nextLine();
    }

}
