package com.korit.study.ch04;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.*;

public class Controller04 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        int arr[] = new int[100];

        for (int i = 2, j = 0; i < 101; i++) {
            if(i % 4 == 0) {
                //System.out.println(i );
                list.add(i);

            }
        }
        System.out.println(list);

        for(int i = 0; i < 20; i++) {
            int n = i + 1;
//            System.out.printf("%,d = %s\n", n , n % 2 == 0 ? "짝" : "홀");

            if(n % 2 == 0) {
                System.out.printf(n + " = 짝");
            }else {
                System.out.printf(n + " = 홀");
            }

//            if(i == 0) i+= 1;
//            if(i % 2 == 0) {
//                System.out.printf("%d = 짝\n", i);
//            }else {
//                System.out.printf("%d = 홀\n", i);
//            }

            if (n % 2 == 0) {
                System.out.println(n + " = 짝");
                continue;

            }
            System.out.println(n + " = 홀");
        }


    }
}
