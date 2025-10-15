package com.korit.study.ch18;

public class 다형성 {
    public static void main(String[] args) {
        전원[] 전원들 = new 전원[2];
        전원들[0] = new 컴퓨터(10);
        전원들[1] = new 조명(20);

        for(전원 a : 전원들) {
            a.켠다();
        }

        for(전원 a : 전원들) {
            a.끈다();
        }

        for(전원 p : 전원들) {
            System.out.println(((전자기기) p).get전압());
        }

        for(전원 p : 전원들) {
            if (p instanceof 컴퓨터) { //컴퓨터로 생성된 객체냐?
                ((컴퓨터) p).바이오스부팅();
            } else if (p instanceof 조명) {
                ((조명) p).조명교체필요();
            }

        }

    }
}
