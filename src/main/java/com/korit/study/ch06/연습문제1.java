package com.korit.study.ch06;

import java.util.Date;

public class 연습문제1 {
    public static void main(String[] args) {
        인사하기();
        helloName("쵸비");
        System.out.println(제곱(15));
        System.out.println(nowTime(11, 39));

    }


    public static void 인사하기() {
        System.out.println("안녕하세요!");
    }

    // 매개변수 있음, 리턴값 없음
    // 이름을 받아서 "안녕하세요, [이름]님!"을 출력하는 함수를 작성하세요
    public static void helloName(String name) {
        System.out.println("안녕하세요, " + name + "님!");
    }

    // 매개변수 있음, 리턴값 있음
    // 정수를 받아서 제곱값을 반환하는 함수를 작성하세요
    public static int 제곱(int number) {
        int r1 = (int) Math.pow(number, 2);
        return r1;
    }
    // 매개변수 없음, 리턴값 있음
    // 현재 시간을 "현재 시간입니다"라는 문자열로 반환하는 함수를 작성하세요
    public static String nowTime(int hours, int minutes) {

        Date now = new Date();
        int nowHours = now.getHours();
        int nowMinutes = now.getMinutes();

        return hours == nowHours && minutes == nowMinutes ? "현재 시간입니다" : "현재 시간이 아닙니다";
    }

}
