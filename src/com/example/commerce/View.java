package com.example.commerce;

import java.util.InputMismatchException;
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
                9: 관리자 모드
                0: 종료
                ===========
                """);
        return readInt("선택: ");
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
                """);
        return readInt("선택:");
    }


    public void productCart(Product p) {
        System.out.println(p.getName() + " 상품을 장바구니에 추가 하시겠습니까?\n1: 예 |2. 아니오 \n선택: ");

    }

    public AdminAccount adminLogin() {
        System.out.println("관리자 모드, 아이디와 비밀번호를 입력하세요.");
        System.out.print("아이디:");
        String id = sc.next();
        System.out.print("비밀번호:");
        String pw = sc.next();

        return new AdminAccount(id, pw);
    }


    public int adminMune() {
        System.out.print("""
                ===============
                1. 전체 회원 조회
                2. 회원 추가
                3. 회원 삭제
                0. 메인메뉴로 이동
                ==============
                """);
        return readInt("선택:");
    }

    public Customer addCustomer() {
        sc.nextLine();
        System.out.println("회원 정보를 추가합니다.");

        System.out.print("이름:");
        String name = sc.next();

        System.out.print("이메일:");
        String email = sc.next();


        int phoneNum = readInt("연락처:");

        int amount = readInt("자금:");

        System.out.print("등급:");
        String rank = sc.next();

        return new Customer(name, email, phoneNum, amount, rank);
    }

    private int readInt(String message) { //정수만 입력하게 만드는 검증 로직
        while (true) {
            try {
                System.out.print(message);
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("숫자만 입력해주세요.");
                sc.nextLine();
            }
        }
    }

    public void clearBuffer() { //다른 곳에서 호출 할 수 있게 버퍼삭제 로직을 객체화
        sc.nextLine();
    }

}
