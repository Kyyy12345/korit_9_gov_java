package com.korit.study.ch04;

import java.util.Scanner;

public class Controller06 {
    public static void main(String[] args) {
        // 중첩 반복
//        for (int i = 0; i < 5; i++) {
//            System.out.println("i = " + i);
//            for (int j = 0; j < i; j++) {
//                System.out.println("j = " + j);
//            }
//        }

        /*구구단*/
        Scanner scanner = new Scanner(System.in);


        int startDan = scanner.nextInt();
        int endDan = scanner.nextInt();



        // 여기에 코드를 작성하세요
        // 입력 순서와 Scanner 메서드 조합에 주의
//        for (int i = startDan; i <= endDan; i++) {
//            System.out.println(i + "단");
//            for (int j = 1; j < 10; j++) {
//                System.out.printf("%d x %d = %d\n", i , j , i * j);
//            }
//            System.out.println();
//        }

        int danRange = endDan - startDan + 1;

        for (int i = 0; i < danRange; i++) {
            int dan = (startDan + i);
            System.out.println(dan + "단");
            for (int j = 0; j < 9; j++) {
                int num = j + 1;
                System.out.printf("%d x %d = %d\n", dan , num , dan * num);
            }
            System.out.println();
        }

        for (int i = 0; i < danRange; i++) {
            int dan = (endDan - i);
            System.out.println(dan + "단");
            for (int j = 0; j < 9; j++) {
                int num = 9 - j;
                System.out.printf("%d x %d = %d\n", dan , num , dan * num);
            }
            System.out.println();
        }

        scanner.close();

    }
}
