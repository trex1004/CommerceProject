package com.example.commerce;

import java.util.InputMismatchException;

public class AdminController {
    private final Admin admin = new Admin();
    private final AdminAccount[] adminAccounts = { //관리자 계정 관리
            new AdminAccount("trex", "1004"),
            new AdminAccount("1", "1")
    };

    public void run(View view) {
        AdminAccount inputAccount = view.adminLogin(); //관리자모드 로그인 화면 출력
        boolean isLoginSuccess = false;

        for (AdminAccount adminAccount : adminAccounts) {
            if (adminAccount.matches(inputAccount)) {
                isLoginSuccess = true;
                break;
            }
        }
        if (!isLoginSuccess) {
            System.out.println("아이디 또는 비밀번호가 일치 하지않습니다.");
            return;
        }
        System.out.println("로그인 성공");
        boolean inAdmin = true;
        while (inAdmin) {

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

        }
    }
}

