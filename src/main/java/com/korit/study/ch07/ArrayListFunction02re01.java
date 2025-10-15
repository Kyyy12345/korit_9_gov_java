package com.korit.study.ch07;

import java.util.Scanner;

public class ArrayListFunction02re01 {
    public static void inputLotto() {
        Scanner scanner = new Scanner(System.in);
        int[] inputLotto = new int[0];
        boolean isFind = false;

        for (int i = 0; i < 6; i++) {
            System.out.print("%d번째 숫자 입력: " + (i+1));
            int inputNum = scanner.nextInt();

            if(inputNum > 0 && inputNum < 46) {

            }
        }
    }
    public static void main(String[] args) {

    }



}



