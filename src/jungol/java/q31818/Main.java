package jungol.java.q31818;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        Arrays.sort(arr);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }


        // 4. ---------------------------------
//        Scanner sc = new Scanner(System.in);
//
//        int[] arr= new int[10];
//        for(int i=0; i<10; i++) {
//            arr[i] = sc.nextInt();
//        }
//        int min = arr[0];
//        for (int i =1; i<10; i++) {
//            if(min < arr[i]) {
//                min = arr[i];
//            }
//        }
//        System.out.println(min);
//    }
//
//        // 3. -------------------------------------------
//        Scanner scanner = new Scanner(System.in);
//        int[] arr = new int[10];
//        for (int i = 0; i < 10; i++) {
//            arr[i] = scanner.nextInt();
//        }
//
//        // 가장 작은 수 출력 (입력받을 정수는 1000을 넘지 않는다)
//        int min = 1000;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] < min) {
//                min = arr[i];
//            }
//        }
//        System.out.print(min);
//
//        // List 활용
//        List<Integer> integerList = new ArrayList<>();
//        for (int i = 0; i < 10; i++) {
//            integerList.add(scanner.nextInt());
//        }
//
//        int minValue = integerList.stream().mapToInt(Integer::intValue).min().orElseThrow();
//        System.out.print(minValue);

        // 2. -------------------------------------
//        Scanner sc = new Scanner(System.in);
//        int[] arr = new int[10];
//        // System.out.print("정수 10개 입력 : ");
//        for(int i = 0; i < 10; i++){
//            arr[i] = sc.nextInt();
//        }
//
//        int tmp;
//
//        for(int j = 0; j < arr.length-1; j++){
//            for(int i = 0; i < arr.length-1; i++){
//                if(arr[i] > arr[i+1]){
//                    tmp = arr[i+1];     //swap
//                    arr[i+1] = arr[i];
//                    arr[i] = tmp;
//                }
//                if(arr[i] < arr[i+1]){
//                    continue;
//                }
//            }
//        }
//
//        System.out.println(arr[0]);


        // 1. ----------------------------
//        Scanner sc = new Scanner(System.in);
//        int[] ar = new int[10];
//        for (int i = 0; i < ar.length; i++) {
//            ar[i] = sc.nextInt();
//        }
//
//        int min = 1000; // Integer.MAX_VALUE
//        for (int i = 0; i < ar.length; i++) {
//            if (min > ar[i]) {
//                min = ar[i];
//            }
//        }
//        System.out.println(min);
    }
}
