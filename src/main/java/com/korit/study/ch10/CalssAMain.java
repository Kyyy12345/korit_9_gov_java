package com.korit.study.ch10;

import java.util.Scanner;

public class CalssAMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = "";
        int age = 0;
        String address = "";
        ClassA a = new ClassA();
        a.name = "김준일";
        a.age= 32;

        ClassB b = new ClassB("김준이", 33); // <- 주입한다라고 표현
        System.out.println(b.name);

        ClassB b1 = new ClassB("김준이"); // 오버로딩 하는 이유

        ClassC c = new ClassC(name, age, address);
        ClassC c2 = new ClassC("김준일");
        ClassC c3 = new ClassC();


        System.out.print("이름입력: ");
        name = scanner.nextLine();
        System.out.print("나이입력: ");
        age = scanner.nextInt();
        System.out.printf("%s %d", name, age);

    }
}
