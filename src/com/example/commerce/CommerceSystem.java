package com.example.commerce;

import java.util.InputMismatchException;
import java.util.List;

public class CommerceSystem {
    private final List<Category> menuNames ;
    private final AdminController adminController = new AdminController();

    public CommerceSystem(List<Category> menuNames) { //메뉴 추가 하면 리스트에 저장
        this.menuNames = menuNames;
    }

    public List<Category> getMenuNames() {
        return menuNames;
    }

    public Category getCategory(int menuNum) {
        if (menuNum > 0 && menuNum <= menuNames.size()) {
            return menuNames.get(menuNum - 1);
        } else {
            throw new IllegalArgumentException("없는메뉴");
        }

    }

    public void start(View view) {
        boolean running = true;
        while (running) {
            try {
                int menuNum = view.mainManu(this);
                if (menuNum == 0) return;
                if (menuNum == 9) {

                    adminController.run(view);
                    continue;
                }
                Category selected = this.getCategory(menuNum);

                categoryMenu(selected, view);


            } catch (IllegalArgumentException e) { //메뉴판 및 해당 품목 범위초과 입력시 예외처리
                System.out.println("없는 메뉴 입니다.");

            } catch (InputMismatchException e) { //정수가 아닌 다른 타입을 입력했을때 예외처리
                System.out.println("정수만 입력하세요.");
                view.clearBuffer();
            }
        }
    }

    public void categoryMenu(Category selected, View view) {
        boolean inCategory = true;
        while (inCategory) {
            try {
                int productNum = view.categoryMenu(selected); //선택한 카테고리의 품목 출력

                if (productNum == 0) {
                    inCategory = false;
                    continue;
                }
                Product p = selected.getProduct(productNum);
                view.productCart(p);

            } catch (IllegalArgumentException e) {
                System.out.println("존재하지 않는 상품입니다. 다시 입력해주세요.");
            } catch (InputMismatchException e) {
                System.out.println("정수만 입력해주세요.");
                view.clearBuffer();
            }
        }
    }


}
