package com.korit.study.ch06;

public class star2 {
    public static void main(String[] args) {
        int n = 12;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - 2 - i; j++) {
                System.out.print("*");

            }
            System.out.println();
//            for (int k = 0; k < i+1; k++) {
//                System.out.print("*");
//            }
//
//            System.out.print(i == 0 || i == n - 1 ? "" : " ");

        }


    }
}
