package com.example.commerce;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AdminController {
    private final Admin admin = new Admin();
    Scanner sc = new Scanner(System.in);

    public void run(View view) {
        System.out.println("관리자 모드, 아이디와 비밀번호를 입력하세요.");
        System.out.print("아이디:");
        String id = sc.next();
        System.out.print("비밀번호:");
        String pw = sc.next();

        if (id.equals("trex") && pw.equals("1004")) {
            System.out.println("로그인 성공");
        } else {
            System.out.println("아이디 또는 비밀번호가 일치하지 않습니다.");
            return;
        }

        boolean inAdmin = true;
        while (inAdmin) {
            try {
                int choice = view.adminMune();

                switch (choice) {
                    case 1 -> admin.printCustomers();
                    case 2 -> {
                        Customer newCustomer = view.addCustomer();
                        admin.addCustomer(newCustomer);
                    }
                    case 3 -> System.out.println("삭제");
                    case 0 -> inAdmin = false;
                    default -> System.out.println("없는 메뉴입니다. 다시입력");
                }
            } catch (InputMismatchException e) {
                System.out.println("정수만 입력해주세요.");
                view.clearBuffer();
            }
        }
    }
}
