package com.example.commerce;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CommerceSystem cs = new CommerceSystem();

        boolean running = true;

        while (running) {
            cs.printMenu(); //메인메뉴 출력

            try {
                int menuNum = sc.nextInt(); //메인메뉴 선택
                if (menuNum == 0) { //종료
                    return;
                }

                Category selected = cs.getCategory(menuNum); //메인메뉴
                boolean inCategory = true;

                while (inCategory) {
                    selected.printProducts();
                    int choice = sc.nextInt();
                    inCategory = selected.productChoice(choice);
                }

            } catch (IllegalArgumentException e) {
                System.out.println("없는 메뉴 입니다.");
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("정수만 입력하세요.");
                sc.nextLine();
            }
        }
    }


}