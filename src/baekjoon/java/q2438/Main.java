package baekjoon.java.q2438;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int inputNum = scanner.nextInt();
        String star = "*";
        for (int i = 0; i < inputNum; i++) {
            System.out.printf("%s %n", star);
            star += "*";
        }

        // 1. -----------------------------------
//        Scanner sc = new Scanner(System.in);
//        int N = sc.nextInt();
////        System.out.println(N);
//
//        for (int i = 0; i < N; i++) {        // row
//            for (int j = 0; j <= i; j++) {    // col
//                System.out.print("*");
//            }
//            System.out.println();
//        }
    }
}
