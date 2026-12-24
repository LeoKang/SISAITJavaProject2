package baekjoon.java.q2444;

import java.util.Scanner;

//강윤서 ---------------------------------
//public class star_7 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//
//        for (int i = 1; i <= a; i++) {
//            for (int j = 0; j < a - i; j++) {
//                System.out.print(" ");
//            }
//            for (int j = 0; j < 2 * i - 1; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//        for (int i = a - 1; i > 0; i--) {
//            for (int j = i; j < a; j++) {
//                System.out.print(" ");
//            }
//            for (int j = 0; j < 2 * i - 1; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }
//}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
//        System.out.println(N);

        for (int i = 0; i < N; i++) {
            // print "?"
            for (int j = 0; j < N - i - 1; j++) {
                System.out.print(" ");
            }

            // print "*"
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 0; i < N - 1; i++) {
            // print "?"
            for (int j = 0; j <= i; j++) {
                System.out.print(" ");
            }

            // print "*"
            for (int j = 0; j < 2 * (N - i) - 3; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
