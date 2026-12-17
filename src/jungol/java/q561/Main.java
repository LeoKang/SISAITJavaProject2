package jungol.java.q561;

import java.util.Arrays;
import java.util.Scanner;

// 한형규-------------------------------------
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scanner.nextInt();
        }
        Arrays.sort(arr);

        int maxNumOfUnder = 100;
        int minNumOfOver = 100;
        for (int num : arr) {
            if (num < 100) {
                maxNumOfUnder = num;
            } else {
                minNumOfOver = num;
                break;
            }
        }
        System.out.print(maxNumOfUnder + " " + minNumOfOver);
    }
}

// 2. 이승재 --------------------------------
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int[] arr = new int[10];
//
//        int maxUnder100 = 0;       // 100 미만 중 최댓값 (없으면 0 유지 -> 100 출력)
//        int minOver100 = 10000;    // 100 이상 중 최솟값 (없으면 10000 유지 -> 100 출력)
//
//        for (int i = 0; i < 10; i++) {
//            arr[i] = sc.nextInt();
//
//            if (arr[i] < 100) {
//                if (arr[i] > maxUnder100) {
//                    maxUnder100 = arr[i];
//                }
//            } else {
//                if (arr[i] < minOver100) {
//                    minOver100 = arr[i];
//                }
//            }
//        }
//
//        if (maxUnder100 == 0) {
//            maxUnder100 = 100;
//        }
//        if (minOver100 == 10000) {
//            minOver100 = 100;
//        }
//
//        System.out.println(maxUnder100 + " " + minOver100);
//        sc.close();
//    }
//}

// 1. 강윤서 ------------------------------------
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int max = 0;
//        int min = 10000;
//
//        for (int i = 1; i <= 10; i++) {
//            int a = sc.nextInt();
//
//            if (a < 100) {
//                max = Math.max(max, a);
//            } else {
//                min = Math.min(min, a);
//            }
//        }
//
//        if (max == 0) {
//            max = 100;
//        }
//        if (min == 10000) {
//            min = 100;
//        }
//
//        System.out.println(max + " " + min);
//    }
//}

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int[] ar = new int[10];
//        for (int i = 0; i < ar.length; i++) {
//            ar[i] = sc.nextInt();
//        }
//
//        for (int i = 0; i < ar.length; i++) {
//            System.out.print(ar[i] + " ");
//        }
//
//        int min = 10000, max = 0;
//        for (int v : ar) {
//            if (v < 100) {
//                if (v > max) {
//                    max = v;
//                }
//            }
//        }
//
//        for (int v : ar) {
//            if (v >= 100) {
//                if (v < min) {
//                    min = v;
//                }
//            }
//        }
//
//        if (max == 0)
//            max = 100;
//        if (min == 10000)
//            min = 100;
//
//        System.out.println(max + " " + min);
//    }
//}
