package com.korit.study.ch03;

import java.util.Scanner;

public class OnlineShoppingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String clientId = "";
        String productCode = "";
        String productName = "";
        int entity = 0;
        int basePrice = 0;
        int post = 0;
        String address = "";
        boolean isDeliveryFree = false;
        String DeliveryFree = "";
        int DeliveryFee = 0;


        System.out.print("고객 ID를 입력하세요: ");
        clientId = scanner.nextLine();
        System.out.print("상품 코드를 입력하세요: ");
        productCode = scanner.nextLine();
        System.out.print("상품명을 입력하세요: ");
        productName = scanner.nextLine();
        System.out.print("수량을 입력하세요: ");
        entity = scanner.nextInt();
        System.out.print("단가를 입력하세요: ");
        basePrice = scanner.nextInt();
        System.out.print("우편번호를 입력하세요: ");
        post = scanner.nextInt();
        scanner.nextLine();
        System.out.print("배송 주소를 입력하세요: ");
        address = scanner.nextLine();

        isDeliveryFree = entity * basePrice > 29999;
        DeliveryFree = isDeliveryFree ? "무료 (3만원 이상 결제시 무료)" : "3000원";
        DeliveryFee = isDeliveryFree ? 0 : 3000;

        System.out.println("=== 주문 확인서 ===");
        System.out.println(String.format("""
                고객 ID: %s
                상품 정보:
                  - 상품코드: %s
                  - 상품명: %s
                  - 단가: %,d원 × %d개 = %,d원
                배송 정보:
                  - 우편번호: %d
                  - 주소: %s
                  - 배송비: %s
                총 결제 금액: %,d원
                """, clientId, productCode, productName, basePrice, entity, basePrice * entity,
                post, address, DeliveryFree, (entity * basePrice) + DeliveryFee));
    }
}
