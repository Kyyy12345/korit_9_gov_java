package com.korit.study.ch04;

import java.util.Scanner;

public class Controller0601 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int start = scanner.nextInt();
        int end = scanner.nextInt();

        int len = end - start + 1;

        for(int i = 0;i < len; i++) {
            int dan = (start + i);
            System.out.println(dan+"단");
            for(int j = 0; j < 9; j++) {
                int num = j + 1;
                System.out.printf("%d * %d = %d\n",dan, num, dan * num);
            }
        }
    }
}
