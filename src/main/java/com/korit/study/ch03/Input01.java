package com.korit.study.ch03;

import java.io.InputStream;
import java.util.Scanner;

public class Input01 {
    public static void main(String[] args) {
        System.out.println("!!!");
        //InputStream inputStream = System.in;
        System.out.print("주소 입력: ");
        Scanner sc = new Scanner(System.in);
        //String str2 = sc.next();
        //System.out.println("입력값: " + str2);
        //sc.nextLine();
        String str = sc.nextLine();
        System.out.println("주소: " + str);
        //System.out.println(sc.next());
        //System.out.println(String.format("주소: %s", str));
    }
}
