package com.example.commerce;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class View {
    private final Scanner sc = new Scanner(System.in);

    public int mainManu(CommerceSystem cs) {//메인메뉴 화면 입출력 메서드
        List<Category> categories = cs.getCategories(); //커머스 시스템에서 카테고리 목록 호출 후 저장
        System.out.println("==메인 메뉴==");
        for (int i = 0; i < cs.getCategories().size(); i++) { //호출한 카테고리 목록만큼 반복
            Category category = categories.get(i); // 카테고리 마다 번호 부여
            System.out.println((i + 1) + ": " + category.getCategoryName()); // 카테고리 순서대로 출력
        }
        System.out.print("""
                9: 관리자 모드
                0: 종료
                ===========
                """);
        return readInt("선택: "); //정수 외의 문자나 실수 입력시 재입력 유도 메서드 호출 및 입력값 반환
    }

    public int categoryMenu(Category category) { //해당 카테고리 진입시 상품정보 출력 멕서드
        List<Product> products = category.getProducts(); //해당 카테고리의 상품리스트 호출 및 변수추기화

        System.out.println("===" + category.getCategoryName() + "==="); //카테고리명 동적으로 출력
        for (int i = 0; i < products.size(); i++) { //호출한 상품목록 만큼 반복
            Product p = products.get(i); // 상품목록 호출 후 변수에 저장
            System.out.println((i + 1) + ". " + p.getName() + " | 가격: " +
                    p.getPrice() + "원 | 설명: " + p.getDetail() + " | 재고: " + p.getStock());
        }
        System.out.print("""
                0. 메인메뉴로 이동
                ===================
                """);
        return readInt("선택:");
    }


    public void productCart(Product p) { //장바구니 기능 추가 하기 위한 임시 메서드
        System.out.println(p.getName() + " 상품을 장바구니에 추가 하시겠습니까?\n1: 예 |2. 아니오 \n선택: ");

    }

    public AdminAccount adminLogin() { //관리자 로그인 화면 메서드
        System.out.println("관리자 모드, 아이디와 비밀번호를 입력하세요.");
        System.out.print("아이디:");
        String id = sc.next();
        System.out.print("비밀번호:");
        String pw = sc.next();

        //입력값 반환 (return은 하나의 데이터만 반환하기 때문에 AdminAccount객체를 생성하고 입력한 id와 pw를 담아서 보낸다.  )
        return new AdminAccount(id, pw);
    }


    public int adminMune() { //관리자 계정 로그인 후 진입 화면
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
    public void printCustomers(List<Customer> customers) { //전체 고객 정보 출력 메서드
        System.out.println("======회원목록=====");
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            System.out.println((i + 1) + ". 이름: " + c.getName() + " | 이메일: " + c.getEmail() +
            " | 연락처: " + c.getPhoneNum() + " | 자금: " + c.getAmount() + " 등급: " + c.getRank());
        }
    }

    public Customer addCustomer() { //회원정보 추가 메서드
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

        return new Customer(name, email, phoneNum, amount, rank); //새로 입력받은 고객정보를 반환
    }
    public int deleteCustomer() { // 회원 삭제 번호 입력 메서드
        return readInt("삭제할 회원의 번호를 입력하세요:");
    }


    private int readInt(String message) { //정수만 입력하게 만드는 검증 로직
        while (true) { //정수를 입력할때까지 루프에 남게
            try {
                System.out.print(message); //입력시 sout를 따로 입력하지않고 문자 출력
                return sc.nextInt(); //정수 입력시 메서드 탈출
            } catch (InputMismatchException e) {
                System.out.println("정수만 입력해주세요.");
                sc.nextLine(); //오입력시 버퍼 제거
            }
        }
    }


}
