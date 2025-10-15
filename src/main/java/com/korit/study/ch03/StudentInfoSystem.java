package com.korit.study.ch03;

import java.util.Scanner;

public class StudentInfoSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = "";
        int age = 0;
        int grade = 0;
        int kor = 0;

        System.out.print("학생 이름을 입력하세요: ");
        name = scanner.next();
        System.out.print("나이를 입력하세요: ");
        age = scanner.nextInt();
        System.out.print("학년을 입력하세요: ");
        grade = scanner.nextInt();
        System.out.print("국어 점수를 입력하세요: ");
        kor = scanner.nextInt();
        System.out.print("영어 점수를 입력하세요: ");
        int eng = scanner.nextInt();
        System.out.print("수학 점수를 입력하세요: ");
        int math = scanner.nextInt();
        System.out.print("자기소개를 입력하세요: ");
        scanner.nextLine();
        String mySelf = scanner.nextLine();

        double avg = (double)((kor + eng + math) / 3);
        String avgGrade = avg >= 90 ? "A" : avg >= 80 ? "B" : avg >= 70 ? "C" : "D";
        System.out.println("=== 학생 정보 ===");
        System.out.println("이름: "+name);
        System.out.printf("나이: %d (고등학교 %d학년)\n",age, grade);
        System.out.println("성적: ");
        System.out.printf("\t국어: %d점\n",kor);
        System.out.printf("\t영어: %d점\n",eng);
        System.out.printf("\t수학: %d점\n",math);
        System.out.printf("\t평균: %.1f점 (학점: %s)\n",avg,avgGrade);
        System.out.println("자기소개: "+mySelf);

//        System.out.println(String.format("""
//                이름: %s
//                나이: %d세 (고등학교 %d학년)
//                성적:
//                  국어: %d점
//                  영어: %d점
//                  수학: %d점
//                  평균: %.2f점 (학점: %s)
//                자기소개: %s
//                """,name, age, grade, kor, eng, math, avg, avgGrade, mySelf));


        scanner.close();
    }
}
