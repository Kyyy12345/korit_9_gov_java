package com.korit.study.ch08;

public class Array02 {
    public static void main(String[] args) {
        String[] 사원ID = new String[] {"E1001", "E1002", "E1003", "E1004", "E1005", "E1006", "E1007", "E1008", "E1009", "E1010"};
        String[] 이름 = new String[] {"김민준", "이서연", "박지훈", "최예나"};
        String[] 부서 = new String[] {"영업팀", "마케팅팀", "개발팀", "인사팀"};
        String[] 직급 = new String[] {"사원", "대리", "과장", "차장"};

        //String name = "박지훈";

        int foudIndex = -1;

        for(int i = 0; i < 이름.length; i++) {
            if (이름[i].equals("박지훈")) {
                foudIndex = i;
                break;
            }
        }
        System.out.println(foudIndex);

        printInfo(사원ID, 이름, 부서, 직급, 1);
    }
    public static void printInfo(String[] 사원ID, String[] 이름, String[] 부서, String[] 직급, int index)    {

        String text = String.format(String.format("""
                사원ID : %s
                이름 : %s
                부서 : %s
                직급 : %s
                """, 사원ID[index], 이름[index], 부서[index], 직급[index]));
        System.out.println(text);

        System.out.print(String.format("""
                사원ID : %s
                이름 : %s
                부서 : %s
                직급 : %s
                """, 사원ID[index], 이름[index], 부서[index], 직급[index]));
    }
}
