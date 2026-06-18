package com.example.commerce;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CommerceSystem cs = new CommerceSystem();

        boolean running = true;

        while (running) {
            cs.printmenu(); //메인메뉴 출력
            int menuNum = sc.nextInt(); //메인메뉴 선택

            running = cs.menuFn(menuNum, sc); //메뉴선택 후 반환되는 곳
        }


    }
}