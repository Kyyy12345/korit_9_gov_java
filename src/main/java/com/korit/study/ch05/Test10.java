package com.korit.study.ch05;

import java.util.Arrays;

public class Test10 {
    public static void main(String[] args) {

        //1
        int[] arr = new int[] {10, 20, 30, 40, 50};
        for(int n : arr) {
            System.out.println(n);
        }
        System.out.println();

        //2
        int[] arr2 = new int[] {5, 10, 15, 20, 25};
        int sum = 0;
        for(int n : arr2) {
            sum += n;
        }
        System.out.println("배열 요소들의 합: " + sum);
        System.out.println();

        //3
        int arr3[] = new int[] {23, 45, 12, 67, 89, 11};
        int max = 0;
        for(int n : arr3) {
            if(max < n) max = n;
//            max = n > max ? n : max;
        }
        System.out.println("배열의 최댓값: " + max);
        System.out.println();

        //4
        int arr4[] = new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.print("짝수:");
        for(int n : arr4) {

            if(n % 2 == 0) {
                System.out.print(" " + n);
            }
        }
        System.out.println();
        System.out.println();

        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] evens = new int[0];

        for(int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                int temp[] = new int[evens.length + 1];
                for (int j = 0; j < evens.length; j++) {
                    temp[j] = evens[j];
                }
                evens = temp;
                evens[evens.length - 1] = nums[i];
            }
        }

        //5
        int arr5[] = new int[] {1, 2, 3, 4, 5};
        for(int i = 0; i < arr5.length; i++) {
            System.out.print(arr5[arr5.length - i -1] + " ");
        }
        System.out.println();
        System.out.println();

        //6
        int arr6[] = new int[] {3, 7, 3, 9, 3, 1, 3, 5};
        int count = 0;
        for(int num6 : arr6) {
            if(num6 == 3) {
                count++;
            }
        }
        System.out.println("숫자 3의 개수: " + count + "개");
        System.out.println();

        //7
        int arr7[] = new int[] {80, 90, 75, 85, 95};
        int sum7 = 0;
        for(int n : arr7) {
            sum7 += n;
        }
        System.out.printf("배열의 평균 %.2f\n", (double)sum7 / 5.0);
        System.out.println();

        //8
        int arr8[] = new int[] {1, 2, 3, 4, 5};
        int brr8[] = new int[] {6, 7, 8, 9, 10};
        int abrr[] = new int[5];
        for(int i = 0; i < 5; i++) {
            for(int j = 0; j < 5; j++) {
                if(i == j) {
                    abrr[i] = arr8[i] + brr8[i];
                }

            }
        }

        System.out.print("합 배열: ");
        for(int i = 0; i < abrr.length; i++) {
            System.out.print(abrr[i] + " ");
        }
        System.out.println();
        System.out.println();


        //9
        int arr9[] = new int[] {45, 23, 67, 12, 89, 34, 78};
        int min9 = arr9[0];
        int max9 = 0;

        for(int ar9 : arr9) {
            if(max9 < ar9) {
                max9 = ar9;
            }
        }

        for(int br9 : arr9) {
            if(min9 > br9) {
                min9 = br9;
            }
        }

        System.out.println("최솟값: " + min9 + " 최댓값: " + max9);
        System.out.println();

        //10
        int arr10[] = new int[] {85, 92, 78, 96, 88, 73, 99, 82};


        for(int i = 0, j = 1; i < arr10.length; i++) {
            if(arr10[i] > 89) System.out.printf("학생 %d: %d - %s등급\n", j++, arr10[i], "A");
            else if(arr10[i] > 79) System.out.printf("학생 %d: %d - %s등급\n", j++, arr10[i], "B");
            else if(arr10[i] > 69) System.out.printf("학생 %d: %d - %s등급\n", j++, arr10[i], "C");
            else if(arr10[i] < 70) System.out.printf("학생 %d: %d - %s등급\n", j++, arr10[i], "D");
        }



    }
}
