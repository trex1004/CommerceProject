package com.example.commerce;

import java.util.List;

public class AdminController {
    private final Admin admin = new Admin();
    private final AdminAccount[] adminAccounts = { //관리자 계정 관리(프로그램 실행중에 추가할 일이 없다고 판단해서 리스트 사용 X)
            new AdminAccount("trex", "1004"),
            new AdminAccount("1", "1")
    };

    public void run(View view) {
        AdminAccount inputAccount = view.adminLogin(); //관리자모드 로그인 화면 출력 과 입력값 반환 받음
        boolean isLoginSuccess = false; // 기본적으로 미인증 상태로 설정

        for (AdminAccount adminAccount : adminAccounts) { //관리자 계정을 검증하기위해 준비
            if (adminAccount.matches(inputAccount)) { // 로그인 정보가 일치하는지 검증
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
        while (inAdmin) { //정상 로그인인증 후 관리자 기능 제어 루프 시작

            int choice = view.adminMune(); //관리자메뉴 입출력 화면

            switch (choice) { //입력받은 번호수행 (관리자모드는 추가할 일이 많지 않다고 판단해서 간단한 스위치문)
                case 1 -> {
                    List<Customer> customers = admin.getCustomers(); //고객정보 조회는 admin- 받은 정보는 view통해서 출력
                    view.printCustomers(customers);
                }  //전체 고객정보 조회
                case 2 -> {
                    Customer newCustomer = view.addCustomer(); //고객정보 추가로직 입출력 화면(View)
                    admin.addCustomer(newCustomer); //전달받은값 admin객채의 회원정보 추가 로직에 전달 (View -> Admin)
                }
                case 3 -> {
                    List<Customer> customers = admin.getCustomers(); //등록된 회원정보 조회
                    view.printCustomers(customers); //조회한 정보 출력
                    int deleteCustomerNum = view.deleteCustomer(); // 삭제할 회원정보(번호) 입력
                    admin.removeCustomer(deleteCustomerNum); //넘겨받은 번호 삭제 메서드에 전달

                }
                case 0 -> inAdmin = false; //반복문 탈출
                default -> System.out.println("없는 메뉴입니다. 다시입력");
            }

        }
    }
}

