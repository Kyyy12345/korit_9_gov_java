package com.korit.study.ch11;

import java.util.Scanner;

public class StudyMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 과목명: JAVA 기초
        // 담당 선생님 이름: 김준일
        // 담당 선생님 나이: 32
        // 학생1 ID: 20250001
        // 학생1 이름: 박재현
        // 학생1 나이: 24
        // 학생2 ID: 20250002
        // 학생2 이름: 고대한
        // 학생2 나이: 19
        // 학생3 ID: 20250003
        // 학생3 이름: 양재원
        // 학생3 나이: 27
        // 스터디 객체를 생성하시오.


        //학생 객체 3개를 생성
        Student student1 = new Student(20250001, "박재현", 24);
        Student student2 = new Student(20250002, "고대한", 19);
        Student student3 = new Student(20250003, "양재원", 27);

        //선생 객체 1개 생성
        Teacher teacher = new Teacher("김준일", "32");

        //과목 객체 1개 생성
        Subject subject = new Subject("JAVA", teacher);

        //학생 배열 생성 및 배열에 3명의 학생을 추가
        Student[] students = new Student[]{student1, student2, student3};


        // 스터디 객체 1개 생성
        //Study study = new Study(subject, stuArr);


        /*System.out.print(String.format("""
                과목명: %s
                담당 선생님 이름: %s
                담당 선생님 나이: %s
                """ ,subject.name, teacher.name, teacher.age));
        int i = 0;
        for(Student st : students) {
            if(i < 3) {
                System.out.print(String.format("""
        
        학생%d ID: %d
        학생%d 이름: %s
        학생%d 나이: %d
        
        """,  i, st.id, i,  st.name, i, st.age));
            }
            i++;

        }*/

        //스터디 객체 1개 생성
        Study studys = new Study(subject, students);

        StudyPrintService studyPrintService = new StudyPrintService();
        studyPrintService.printInfoAll(studys);
        System.out.println("======================");
        studyPrintService.printInfoAll(studys);
        System.out.println("======================");
        studyPrintService.printInfoSubject(studys.subject);
        System.out.println("======================");
        studyPrintService.printInfoStudent(studys.students[0]);

    }
}
