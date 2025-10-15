package com.korit.study.ch02;

public class Test2 {
    public static void main(String[] args) {
        int lev = 75;
        int jobCode = 1; //1. 전사, 2.마법사, 3.궁수, 4.도적
        int equipGrade = 4; // 1-5등급
        int skillPoints =95;

        //직업문자열
        String job = jobCode == 1 ? "전사" : jobCode == 2 ? "마법사" : jobCode == 3 ? "궁수" : "도적";

        //직업별 계수 계산 (삼항 연산자 사용)
        double jobMultiplier = jobCode == 1 ? 1.5 : jobCode == 2 ? 1.2 : jobCode == 3 ? 1.3 : 1.1;

        // 기본 능력치 계산
        int baseStats = (int)(lev * jobMultiplier);

        // 스킬 보너스 계산(최대 50%)
        int skillRate = Math.max((skillPoints / 10 * 5),50);
        double skillBonus = baseStats * (skillRate / 100.0);

        // 장비 보정 계산(%)
        double equipRate = equipGrade == 1 ? 0.0: equipGrade == 2 ? 0.1:
                equipGrade == 3 ? 0.25: equipGrade == 4 ? 0.5: 1 ;
        double equipBonus = baseStats * equipRate;

        // 직업 특성 보너스 계산
        double jobSpecialBonus = 0.0;
        String jobSpecialText = "";
        if(jobCode == 1 && lev > 49) {
            jobSpecialBonus = baseStats * 0.2;
            jobSpecialText = "(레벨 50+ 전사20% 보너스)";

        }else if(jobCode == 2 && skillPoints > 79) {
            jobSpecialBonus = baseStats * 0.3;
            jobSpecialText = "스킬 80+ 마법사 30% 보너스";
        }else if(jobCode == 3 && equipGrade >3) {
            jobSpecialBonus = baseStats * 0.25;
            jobSpecialText = "(장비 4+ 궁수 25% 보너스)";
        } else if (jobCode == 4 && lev % 2 == 1) {
            jobSpecialBonus = baseStats * 0.15;
            jobSpecialText = "(홀수 레벨 도적 15% 보너스)";
        }

        // 최종 능력치 계산
        int finalStats = (int)(baseStats + skillBonus + equipBonus + jobSpecialBonus);

        //전투력 등급 계산
        String combatRank = finalStats > 7999 ? "S" : finalStats < 8000 && finalStats > 5999 ?
                "A" : finalStats < 6000 && finalStats >3999 ? "B" : finalStats<4000 && finalStats
                > 1999 ? "C" : "D" ;


        // 직업명 계산
        //String jobName = ;

        //결과 출력
        System.out.println("=== 캐릭터 스텟 ===");
        System.out.println("직업: "+ job + " (Lv." + lev+")");
        System.out.println("기본 능력치: " + baseStats);
        System.out.println("장비 보정: +" + (int)equipBonus +"(" + (int)(equipRate * 100) + "% 보너스)");
        System.out.println("스킬 보너스: +"+(int)(skillBonus) + "(" + (int)(skillRate) + "% 보너스)");
        System.out.printf("직업 특성 보너스: +%.0f %s%n", jobSpecialBonus,jobSpecialText);
        System.out.println("최종 능력치: " + finalStats);
        System.out.println("전투력 등급: "+combatRank);


        //출력 구현
    }
}
