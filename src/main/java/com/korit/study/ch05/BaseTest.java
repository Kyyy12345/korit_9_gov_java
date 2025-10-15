package com.korit.study.ch05;

import java.util.Scanner;

public class BaseTest {
    public static void main(String[] args) {
//        1번 (조건문 - 삼항연산자)
//
//        정수 num을 입력받아 num이 100 이상이면 "100 이상입니다.", 아니면 "100 미만입니다."라고 출력하는 프로그램을 작성하시오.
//        (삼항 연산자 사용)

        Scanner scanner = new Scanner(System.in);
        System.out.println("정수입력: ");
        int num = scanner.nextInt();

        if (num > 99) System.out.println("100 이상입니다.");
        else if (num < 100) System.out.println("100 미만입니다.");

//
//        2번 (if ~ else if)
//
//        정수 점수 score를 입력받아 다음 기준으로 학점을 출력하는 프로그램을 작성하시오.
//
//        90점 이상: A
//
//        80점 이상: B
//
//        70점 이상: C
//
//        그 외: D
        System.out.print("점수 입력: ");
        int score = scanner.nextInt();
        if (score > 89) System.out.println("A");
        else if (score > 79) System.out.println("B");
        else if (score > 69) System.out.println("C");
        else System.out.println("D");


//
//        3번 (switch문)
//
//        문자열로 "봄", "여름", "가을", "겨울" 중 하나를 입력받아 해당 계절에 맞는 메시지를 출력하시오.
//        예: "여름" → "더운 여름입니다."

        System.out.print("계절 입력: ");
        String str = scanner.nextLine();
        switch (str) {
            case ("봄"):
                System.out.println("봄입니다.");
            case ("여름"):
                System.out.println("여름입니다.");
            case ("가을"):
                System.out.println("가을입니다.");
            case ("겨울"):
                System.out.println("겨울입니다.");
            default:
                System.out.println("다시 입력하세요.");
        }


//
//        4번 (while문)
//
//        사용자로부터 "y"를 입력받을 때까지 계속 "계속 반복 중..."을 출력하는 프로그램을 작성하시오. "y"를 입력하면 반복을 종료하고 "종료되었습니다."를 출력한다.
//


        while (true) {
            System.out.println("입력: ");
            String ch = scanner.nextLine();
            if (ch.equals("Y"))
                break;
            System.out.println("계속 반복중...");
        }


//        5번 (for문)
//
//        1부터 10까지의 정수 중 짝수만 출력하는 프로그램을 작성하시오.
//

        for (int i = 0; i < 10; i++) {
            int n = i + 1;
            if (n % 2 == 0) System.out.println(n);
        }




//        6번 (중첩 for문 - 구구단)
//
//        사용자로부터 단(dan)을 입력받아 해당 단의 구구단을 출력하는 프로그램을 작성하시오.
//                예: 입력 3 →
//
//        3 x 1 = 3
//        3 x 2 = 6
//...
//        3 x 9 = 27

        System.out.println("몇단?");
        int dan = scanner.nextInt();
        for(int i=0; i<10; i++) {
            int nu = i + 1;
            System.out.printf("%d * %d = %d\n", dan, i, dan * i);
        }
//
//        7번 (for문 응용)
//
//        1부터 20까지 정수를 출력하되, 홀수는 "홀", 짝수는 "짝"을 함께 출력하는 프로그램을 작성하시오.
//                예:
//
//        1 = 홀
//        2 = 짝
//        3 = 홀
//...
        for(int i = 0; i < 20; i++) {
            int num2 = i + 1;
            if(num2 % 2 == 0) {
                System.out.println("짝");
            }else System.out.println("홀");
        }

//
//        8번 (배열 기초)
//
//        정수 배열 {10, 20, 30, 40, 50}을 선언하고, 배열의 모든 값을 한 줄씩 출력하시오.
        int arr[] = new int[] {10, 20, 30, 40, 50};
        for(int n : arr) {
            System.out.println(n);
        }

//
//        9번 (배열 + for문)
//
//        문자열 배열 {"사과", "바나나", "딸기"}를 선언하고, "과일: 사과", "과일: 바나나", "과일: 딸기" 형식으로 출력하는 프로그램을 작성하시오.
//
        String fruit[] = new String[] {"사과", "바나나", "딸기"};
        for(String st : fruit) {
            System.out.printf("과일: %s ",st);
        }

//        10번 (Scanner + 배열)
//
//        사용자로부터 학생 3명의 이름을 입력받아 문자열 배열에 저장하고, 입력이 끝난 후 "입력된 학생들: 이름1, 이름2, 이름3" 형식으로 출력하시오.

        System.out.print("학생 3명 이름: ");
        String st1 = scanner.nextLine();
        String str3[] = new String[3];
        str3 = st1.split(" ");
        System.out.printf("입력된 학생들: %s, %s, %s",str3[0], str3[1], str3[2]);

    }
}
