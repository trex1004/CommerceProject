package com.example.commerce;

import java.util.ArrayList;
import java.util.List;

public class CommerceSystem {
    private List<String> menuNames = new ArrayList<>();

    public CommerceSystem() { //메뉴 추가 하면 리스트에 저장
        menuNames.add("전자제품");
        menuNames.add("의류");
        menuNames.add("식품");

    }

    public void printmenu() { //메인 메뉴 리스트 출력
        System.out.println("==메인 메뉴==");
        for (int i = 0; i < menuNames.size(); i++) {
            System.out.println((i + 1) + ": " + menuNames.get(i));
        }
        System.out.println("0: 종료\n===========");
    }

    public boolean menuFn(int menuNum) { //메뉴선택 번호 받고 해당 기능 수행
        if (menuNum == 0) {
            System.out.println("프로그램을 종료합니다.");
            return false;
        }
        if (menuNum > 0 && menuNum <= menuNames.size()) {  //선택한 메뉴 있는지 확인 후 해당 메뉴로 넘어 갈 준비
            String selectedMenu = menuNames.get(menuNum - 1);
            System.out.println(selectedMenu +" 카테고리");
            return true;
        } else { //추 후에 예외처리로 수정예정
            System.out.println("잘못된 선택입니다.");
            return true;
        }
    }

}
