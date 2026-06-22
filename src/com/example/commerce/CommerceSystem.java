package com.example.commerce;

import java.util.List;

public class CommerceSystem { //각 도메인의 흐름제어
    private final List<Category> categories; //카테고리 리스트 저장하는 변수
    private final AdminController adminController = new AdminController(); //관리자 기능을 따로 관리 하기위해 인스턴스화

    public CommerceSystem(List<Category> menuNames) { //메뉴 추가 하면 리스트에 저장
        this.categories = menuNames;
    }

    public List<Category> getCategories() { //카테고리 리스트를 조회할 수 있는 통로
        return categories;
    }

    public Category getCategory(int menuNum) { //입렵한 번호가 해당 카테고리에 있는지 검증후 찾는 메서드
        if (menuNum > 0 && menuNum <= categories.size()) {
            return categories.get(menuNum - 1);
        } else {
            throw new IllegalArgumentException("없는 메뉴");
        }

    }

    public void start(View view) { //메인에서 호출하고 View view타입으로 값을 전달 받겠다는 의미
        while (true) {
            try {
                int menuNum = view.mainManu(this); //메뉴판 출력과 선택번호 반환 받음
                if (menuNum == 0) return; //0으로 받으면 종료
                if (menuNum == 9) {

                    adminController.run(view); // 9로받으면 관리자모드진입
                    continue;
                }
                Category selected = this.getCategory(menuNum); // 받은 번호를 미리 설정해둔 카테고리로 진입할 값으로 선언

                categoryMenu(selected, view); // 해당 카테고리 번호 전달


            } catch (IllegalArgumentException e) { //메뉴판 및 해당 품목 범위초과 입력시 예외처리
                System.out.println("없는 메뉴 입니다.");

            }

        }
    }

    public void categoryMenu(Category selected, View view) { //카테고리에서 품목조회하는 메서드
        boolean inCategory = true;
        while (inCategory) {
            try {
                int productNum = view.categoryMenu(selected); //선택한 카테고리의 품목 출력

                if (productNum == 0) { //0번입력시 반복문 종료 후 메서드 탈출
                    inCategory = false;
                    continue;
                }
                Product p = selected.getProduct(productNum); //상품 번호 선택시 장바구니기능(미구현)
                view.productCart(p);

            } catch (IllegalArgumentException e) {
                System.out.println("존재하지 않는 상품입니다. 다시 입력해주세요.");
            }
        }
    }
}



