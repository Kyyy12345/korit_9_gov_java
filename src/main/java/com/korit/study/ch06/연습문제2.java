package com.korit.study.ch06;

public class 연습문제2 {
    public static void main(String[] args) {
        System.out.println(add(3, 5));
        System.out.println(add(3.0, 5.0));
        System.out.println(add(3, 5, 8));
        printInfo("쵸비");
        printInfo("쵸비", 25);
        printInfo("쵸비", 25, "가좌고");
    }

    // 정수 2개를 더하는 함수
    public static int add(int a, int b) {
        return a + b;
    }

    // 실수 2개를 더하는 함수를 오버로딩으로 작성하세요
    public static int add(double a, double b) {
        return (int)(a + b);
    }

    // 정수 3개를 더하는 함수를 오버로딩으로 작성하세요
    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    // 이름만 출력하는 함수
    public static void printInfo(String name) {
        System.out.println("이름: " + name);
        System.out.println();
    }

    // 이름과 나이를 출력하는 함수를 오버로딩으로 작성하세요
    // 이름, 나이, 학교를 출력하는 함수도 오버로딩으로 작성하세요
    public static void printInfo(String name, int age) {
        System.out.println("이름: " + name);
        System.out.println("나이: " + age);
        System.out.println();
    }

    public static void printInfo(String name, int age, String school) {
        System.out.println("이름: " + name);
        System.out.println("나이: " + age);
        //printInfo(name, age);
        System.out.println("학교: " + school);
    }

}
