package com.korit.study.ch06;

public class star {
    public static void main(String[] args) {
        for(int i = 0; i < 5; i++) {
            int n = i + 1;
            if(n == 1) System.out.println("*");
            else if(n == 2) System.out.println("**");
            else if(n == 3) System.out.println("***");
            else if(n == 4) System.out.println("****");
            else System.out.println("*****");
        }

        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < i + 1; j++){
                System.out.printf("* ");
            }
            System.out.println();

        }

        /*
        ****
        ***
        **
        *
         */

        System.out.println();
        for(int i = 0; i < 4; i++) {
            for(int j = 4 - i; j > 0; j--){
                System.out.printf("*");
            }
            System.out.println();

        }

        /*
           *
          ***
         *****
        *******
         */

        System.out.println();
        for(int i = 0; i < 4; i++) {
            for(int j = 3 - i; j > 0; j--){
                System.out.print(" ");

            }
            for(int k = 0; k < i * 2 + 1 ; k++) {
                System.out.print("*");
            }
            System.out.println();

        }

        System.out.println();
        for(int i = 0; i < 4; i++) {
            for(int j = 3 - i; j > 0; j--){
                System.out.print(" ");

            }
            for(int k = 0; k < i + 1 ; k++) {
                System.out.print("*");
            }
            System.out.println();

        }

        System.out.println();
        int n = 12;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n - i - 2; j++) {
                System.out.print("*");
            }
//            for (int j = 0; j < (i < 2 ? i : i < n - 1 ? 1 : n - 1 - i); j++) {
//                System.out.print(" ");
//            }
            System.out.print(i == 0 || i == n - 1 ? "" : " ");
            for (int j = 0; j < i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();

    }
}
