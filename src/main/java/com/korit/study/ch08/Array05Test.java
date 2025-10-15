package com.korit.study.ch08;

import java.util.Scanner;

public class Array05Test {
    public static String[] names = new String[]{"김준일", "김준이", "김준삼", "김준사", "김준오", "김준육", "김준칠", "김준팔", "김준구"};
    public static String[] products = new String[]{"탄지로", "렌고쿠", "기유", "아카자", "도우마", "코쿠시보", "무잔", "젠이츠", "네즈코"};
    public static String[] prices = new String[]{"500000", "300000", "400000", "700000", "800000", "1000000", "5000000", "200000", "800000"};
    public static int getProductAndPricesLen() {
        return products.length == prices.length ? products.length : 0;
    }

    public static void main(String[] args) {
        // 추가(Create), 수정(Update), 삭제(Delete), 조회(Read)
        Scanner scanner = new Scanner(System.in);

        System.out.println("===========이름 관리 시스템==========");
//        System.out.println("1.추가 2. 수정 3. 삭제 4. 조회");
//        System.out.println("================================");
//        System.out.print("번호 입력: " );
        showMainMenuView();


    }

    public static void showMainMenuView() {
        Scanner scanner = new Scanner(System.in);
        boolean isExit = false;
        while (!isExit) {
            System.out.println("1. 상품 추가");
            System.out.println("2. 상품 조회");
            System.out.println("3. 상품 수정");
            System.out.println("4. 상품 삭제");
            System.out.println("0. 종료");
            System.out.print("선택: ");
            int selectedNumber = scanner.nextInt();
            scanner.nextLine();



            if (selectedNumber == 0) {
                isExit = true;
            } else if (selectedNumber == 1) {
                registerProduct();
            } else if (selectedNumber == 2) {
                showNameList();
            } else if (selectedNumber == 3) {
                updateName();
            } else if (selectedNumber == 4) {
                deleteName();
            }
        }
    }

    public static void registerName() {
        Scanner scanner = new Scanner(System.in);
        String newName = null;
        while (true) {
            System.out.println("[이름 추가 기능]");
            System.out.print("이름 입력: ");
            newName = scanner.nextLine();
            if (findByProduct(newName) == null) {
                break;
            }
            System.out.println("이미 존재하는 이름입니다. 다시 입력하세요.");
        }

        addName(newName);
        System.out.println("이름 추가 완료.");

    }

    public static void registerProduct() {
        Scanner scanner = new Scanner(System.in);
        String newName = null;
        String pri = null;
        while (true) {
            System.out.println("[상품 추가 기능]");
            System.out.print("상품 입력: ");
            newName = scanner.nextLine();
            System.out.print("가격 입력: ");
            pri = scanner.nextLine();
            if (findByProduct(newName) == null) {
                break;
            }
            System.out.println("이미 존재하는 상품입니다. 다시 입력하세요.");
            if (findByPrices(pri) == null) {
                break;
            }
            System.out.println("이미 존재하는 상품의 가격입니다. 다시 입력하세요.");
        }

        addProduct(newName);
        System.out.println("상품 추가 완료.");
        addPrices(pri);
        System.out.println("가격 추가 완료.");

    }

    public static String findByProduct(String name) {
        for (String n : products) {
            if (n.equals(name)) {
                return n;
            }
        }
        return null;
    }

    public static String findByPrices(String name) {
        for (String n : prices) {
            if (n.equals(name)) {
                return n;
            }
        }
        return null;
    }


    public static void addName(String newName) {
        String[] newArray = new String[names.length + 1];
        for (int i = 0; i < names.length; i++) {
            newArray[i] = names[i];
        }
        newArray[newArray.length - 1] = newName;
        names = newArray;
    }

    public static void addProduct(String newName) {
        String[] newArray = new String[products.length + 1];
        for (int i = 0; i < products.length; i++) {
            newArray[i] = products[i];
        }
        newArray[newArray.length - 1] = newName;
        products = newArray;
    }

    public static void addPrices(String price) {
        String[] newPricesArray = new String[prices.length + 1];
        for (int i = 0; i < prices.length; i++) {
            newPricesArray[i] = prices[i];
        }
        newPricesArray[newPricesArray.length - 1] = price;
        prices = newPricesArray;
    }

    public static void showNameList() {
        Scanner scanner = new Scanner(System.in);
        int size = 2;
        while (true) {
            System.out.println("사용자 정보 조회");
            System.out.println("뒤로 가려면 0을 입력하세요.");
            System.out.printf("페이지 번호 입력(1 ~ %d): ", getLastPage(size));
            int selectedPage = scanner.nextInt();
            scanner.nextLine();

            if(selectedPage == 0) {
                break;
            } else if (selectedPage > getLastPage(size)) {
                System.out.println("해당 페이지는 찾을 수 없습니다.");
            } else {
                String[] productsOfPagination = productscheckName(selectedPage, size);
                String[] pricesOfPagination = pricescheckName(selectedPage, size);

                for (int i = 0; i < productsOfPagination.length; i++) {
                    System.out.printf("%d. %s %,d원\n", i + 1, productsOfPagination[i], Integer.parseInt(pricesOfPagination[i]));
                }
                System.out.println();
            }
        }


    }

    public static int getLastPage(int size) {

            return products.length % size == 0 && prices.length % size == 0 ? products.length / size : products.length / size + 1;
    }

    public static String[] productscheckName(int page, int size) {
        int startIndex = (page - 1) * size;
        int lastPage = getLastPage(size);
        boolean isLast =  page == lastPage;
        int paginztionArraySize = isLast && getProductAndPricesLen() % size != 0 ? getProductAndPricesLen() % size : size;
        String[] productspaginationArray = new String[paginztionArraySize];

        for (int i = startIndex; i < startIndex + paginztionArraySize; i++) {
            productspaginationArray[i - startIndex] = products[i];

        }
        return productspaginationArray;

    }

    public static String[] pricescheckName(int page, int size) {
        int startIndex = (page - 1) * size;
        int lastPage = getLastPage(size);
        boolean isLast =  page == lastPage;
        int paginztionArraySize = isLast && getProductAndPricesLen() % size != 0 ? getProductAndPricesLen() % size : size;

        String[] pricespaginationArray = new String[paginztionArraySize];
        for (int i = startIndex; i < startIndex + paginztionArraySize; i++) {

            pricespaginationArray[i - startIndex] = prices[i];
        }
        return pricespaginationArray;

    }

    public static void updateName() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("[이름 추가 기능]");
        System.out.print("이름 입력: ");
        String newName = scanner.nextLine();
    }

    public static void deleteName() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("[이름 추가 기능]");
        System.out.print("이름 입력: ");
        String newName = scanner.nextLine();
    }


}
