package com.korit.study.ch06;

import static com.korit.study.ch06.연습문제4.GradeSystem.printStudentInfo;

public class 연습문제4 {

    public static void main(String[] args) {
        printStudentInfo("홍길동", 80, 85, 90);
        printStudentInfo("김철수", 95, 88, 92);
    }

    public class GradeSystem {
        // 평균을 계산하는 함수 (정수 2개)
        public static double average(int score1, int score2) {
            // 구현하세요
            double avg = (score1 + score2) / 2.0;
            return avg;
        }

        // 평균을 계산하는 함수 (정수 3개) - 오버로딩
        public static double average(int score1, int score2, int score3) {
            // 구현하세요
            double avg2 = (score1 + score2 + score3) / 3.0;
            return avg2;
        }

        // 등급을 반환하는 함수
        public static char getGrade(double average) {
            // 90이상: A, 80이상: B, 70이상: C, 그 외: F
            // 구현하세요
            if (average > 89) return 'A';
            else if (average > 79) return 'B';
            else if (average > 69) return 'C';
            else return 'F';
        }

        // 학생 정보를 출력하는 함수
        public static void printStudentInfo(String name, int score1, int score2, int score3) {
            // average()와 getGrade() 함수를 호출하여 학생 정보를 출력하세요
            // 출력 형식: "홍길동 학생의 평균: 85.0, 등급: B"
            double stuAvg = average(score1, score2, score3);
            char stuGrade = getGrade(stuAvg);
            System.out.printf("%s 학생의 평균: %.1f, 등급: %s\n", name, stuAvg, stuGrade);
        }
        public static void printStudentInfo(String name, int score1, int score2) {
            // average()와 getGrade() 함수를 호출하여 학생 정보를 출력하세요
            // 출력 형식: "홍길동 학생의 평균: 85.0, 등급: B"
            double stuAvg = average(score1, score2);
            char stuGrade = getGrade(stuAvg);
            System.out.printf("%s 학생의 평균: %.1f, 등급: %s\n", name, stuAvg, stuGrade);
        }


    }
}
