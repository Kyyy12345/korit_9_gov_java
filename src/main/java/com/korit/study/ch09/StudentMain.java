package com.korit.study.ch09;

public class StudentMain {
    static class Student {
        String name;
        int age;
        boolean gender;

        void printInfo() {
            System.out.println("학생 정보 출력: ");
            System.out.println("이름: " + name);
            System.out.println("나이: " + age);
            System.out.println("성별: " + (gender ? "남" : "여"));

        }

        /*Student(String name, int age, boolean gender) {
            this.name = name;
            this.age = age;
            this.gender = gender;
        }*/
    }



    public static void main(String[] args) {
        // 2명의 학생정보를 객체를 사용하여 정의하고 출력하는 프로그램을 작성하시오.
        /*
        이름 : 김준일
        나이 : 32
        성별 : 남(true)


        이름 : 김준이
        나이 : 33
        성별 : 여(false)
         */
        Student st1 = new Student();
        Student st2 = new Student();


        st1.name = "김준일";
        st2.name = "김준이";
        st1.age = 32;
        st2.age = 33;

        st1.gender = true;
        st2.gender = false;

        System.out.println(st1.name);
        System.out.println(st2.name);
        System.out.println(st1.age);
        System.out.println(st2.age);
        System.out.println(st1.gender);
        System.out.println(st2.gender);
        st1.printInfo();



    }
}
