package com.korit.study.ch02;

public class Test {
    public static void main(String[] args) {
        //문제 1: 복잡한 급여 계산 시스템
        //주어진 변수값들로 복잡한 급여 계산 시스템을 삼항 연사자만을 사용하여 구현하세요
        int baseSalary = 4000000; //기본급
        int workYears = 12; //근무년수
        int position = 3; //직급코드(1:사원, 2:대리, 3:과장, 4:부장)
        int overtimeHours = 15;
        String st = position == 4 ? "부장" : position == 3 ? "과장" : position == 2
                ? "대리" : "사원";
        int stMoney = position == 4 ? 2000000 : position == 3 ? 1000000 : position == 2
                ? 500000 : 0;
        int yearMoney = (int)(workYears > 15 ? baseSalary * 0.2 : workYears > 6 && workYears < 16
                ? baseSalary * 0.1 : workYears > 2 && workYears < 8? baseSalary * 0.05 : baseSalary * 0.0);
        int yearB = (int)(workYears > 15 ? 20 : workYears > 6 && workYears < 16
                ? 10 : workYears > 2 && workYears < 8? 5 : 0);
        int nightMoney = (int)(overtimeHours < 11 ? overtimeHours * 10000 : 100000+(overtimeHours-10) * 15000);
        int scMoney = position == 4 && workYears > 14? 500000 : 0;
        int allMoney = baseSalary + stMoney + yearMoney + nightMoney + scMoney;
        int taxB = allMoney <= 5000000 ? 10 : 15;
        int tax = allMoney <= 5000000 ? (int)(allMoney * 0.1) : (int)(allMoney * 0.15);



        //테스트케이스 2(추가로 테스트해볼 값들)
        // int baseSalary = 3500000, workYears = 18, position = 4, overTimeHours = 8;
        // int baseSalary = 2800000, workYears = 5, position = 2, overTimeHours = 25;

        System.out.println("=== 급여 명세서 ===");
        System.out.println("기본급: "+String.format("%,d",baseSalary));
        System.out.println("직급: "+ st);
        System.out.println("직급수당: "+String.format("%,d",stMoney));
        System.out.println("연차수당: "+String.format("%,d",yearMoney)+" (" + yearB+ "%)");
        System.out.println("야근수당: "+String.format("%,d",nightMoney)+ " (기본 10시간 + 초과 " + (int)(overtimeHours - 10) + "시간)");
        System.out.println("특별보너스: "+scMoney);
        System.out.println("총 지급액: "+String.format("%,d",allMoney));
        System.out.println("세금(" +taxB+ "%): "+ String.format("%,d",tax));
        System.out.println("실수령액: "+String.format("%,d",allMoney - tax));

    }
}
