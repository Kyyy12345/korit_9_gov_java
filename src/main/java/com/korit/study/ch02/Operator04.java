package com.korit.study.ch02;

public class Operator04 {
    public static void main(String[] args) {
        int a = 10;
        int b = 2;


        int 키 = 170;
        int 몸무게 = 65;
        double BMI = 몸무게 / (Math.pow((키 / 100.0),2)); // 키에서 100을 나눈 결과의 제곱을 몸무게에서 나눈 결과
        boolean 저체중 = BMI < 18.5; // 18.5미만
        boolean 정상 = BMI >= 18.5 && BMI < 25.0; // 18.5에서 24.9사이
        boolean 과체중 = BMI >= 25.0 && BMI < 30.0; // 25에서 29.9사이
        boolean 비만 = BMI >= 30.0;
        System.out.println(BMI);
        System.out.println("저체중: " + 저체중);
        System.out.println("정상: " + 정상);
        System.out.println("과체중: " + 과체중);
        System.out.println("비만: " + 비만);
        System.out.println();


        // 급여 계산(근로기준법 총근로시간 40시간(주간), 나머지는 시간외 근무시간)
        int 기본급 = 2400000;
        int 근무시간 = 52 * 4; // 208
        int 시급 = 기본급 / 160;
        int 시간외수당 = (int) (시급 * 1.5 * 48);
        int 총급여 = 2400000 + 시간외수당; // 기본급 + (시간외 수당 * 1.5배)
        int 세금 = (int)(총급여 * 0.1); // 총급여의 10%
        int 지급급여 = 총급여 - 세금; // 총급여 - 세금
        System.out.println("총급여: " + 총급여);
        System.out.println("세금: " + 세금);
        System.out.println("지급급여: " + 지급급여);


    }
}
