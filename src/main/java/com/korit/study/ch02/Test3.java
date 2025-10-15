package com.korit.study.ch02;

public class Test3 {
    public static void main(String[] args) {
        int productPrice = 25000;
        int memberGrade = 4; //1. 브론즈 2. 실버 3. 골드 4. 플레티넘
        int quantity = 25;
        String couponCode = "VIP"; // SAVE10/SAVE20/FRIST/VIP/NONE

        //총 삼품 금액
        int totalAmount = productPrice * quantity;

        //수량 할인율 계산
        double quantityDiscountRate = quantity > 19 ? 0.15 : quantity > 9 ? 0.1 : quantity > 4 ? 0.05 : 0.0;
        double quantityDiscountPrice = quantityDiscountRate * totalAmount;

        //회원 할인율 계산
        double memberDiscountRate = memberGrade == 4 ? 0.12 : memberGrade == 3 ? 0.07 :
                memberGrade == 2 ? 0.03 : 0;
        double memberDiscountPride = memberDiscountRate * totalAmount;

        //쿠폰 할인율 계산 (복합 조건)
        double couponDiscountRate = memberGrade == 4 && quantity > 19 ? 0.25 : totalAmount > 99999 ? 0.15 :
                memberGrade == 4 ? 0.2 : memberGrade >= 3 ? 0.1 : 0;
        double couponDiscountPride = couponDiscountRate * totalAmount;

        //특별 할인 계산
        double specialDiscountRate = memberGrade == 4 && quantity > 19 && totalAmount > 499999 ? 0.05 : 0;
        double specialDiscountPride = specialDiscountRate * totalAmount;

        //총 할인율 계산(최대 50% 제한)
        double totalDiscountRate = (int) ((quantityDiscountRate + memberDiscountRate + couponDiscountRate + specialDiscountRate) * 100.0)
                > 0.49 ? 0.5 : (int) ((quantityDiscountRate + memberDiscountRate + couponDiscountRate + specialDiscountRate) * 100.0);
        String totalDiscountText = totalDiscountRate == 0.5 ? "상한적용" : "";

        //할인 금육 계산
        int discountAmount = (int)(totalDiscountRate * totalAmount);

        //결제 금액 계산
        int paymentAmount = totalAmount - discountAmount;

        //배송비 계산
        int shippingFee = paymentAmount > 29999 || memberGrade >2 ? 0 : 3000;

        //최종 결제 금액
        int finalAmount = paymentAmount + shippingFee;

        //회원 등급명
        String gradeName = "VIP";

        //결과 출력
        System.out.println("=== 주문 결산서 ===");
        System.out.println("회원 등급: "+gradeName);
        System.out.printf("상품 단가: " + String.format("%,d",productPrice) +"원 * " + quantity + "개 = "+ String.format("%,d", productPrice*quantity) + "원\n\n");
        System.out.println("할인 내역:");
        System.out.println("- 수량 할인: " + (int)(quantityDiscountRate*100.0) + "% (-" + String.format("%,d",(int)quantityDiscountPrice)+"원)");
        System.out.println("- 회원 할인: " + (int)(memberDiscountRate*100.0) + "% (-" + String.format("%,d",(int)memberDiscountPride)+"원)");
        System.out.println("- 쿠폰 할인: (" +couponCode + "): " + (int)(couponDiscountRate*100.0) + "% (-" + String.format("%,d",(int)couponDiscountPride)+"원)");
        System.out.println("- 특별 할인: " + (int)(specialDiscountRate*100.0) + "% (-" + String.format("%,d",(int)specialDiscountPride)+"원)");
        System.out.println("총 할인율: " +(int)(totalDiscountRate*100.0) + "% (" + totalDiscountText + ")");
        System.out.println("총 할인금액: -" + String.format("%,d", discountAmount) + "원\n");
        System.out.println("결제 금액: "+String.format("%,d", paymentAmount) + "원");
        System.out.println("배송비: "+String.format("%,d", shippingFee) + "원");
        System.out.println("최종 결제 금액: " +String.format("%,d", finalAmount) + "원");


    }
}
