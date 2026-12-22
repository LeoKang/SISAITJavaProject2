package baekjoon.java.q2442;

import java.util.Scanner;

// 한형규 -----------------------------------------
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        String star = "*";
        for (int row = 0; row < n; row++) {
            for (int column = n - 1; column > row; column--) {
                System.out.print(" ");
            }
            System.out.print(star);
            star = star + "*" + "*";
            System.out.println();
        }
    }
}


//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int N = sc.nextInt();
//
//        for (int i = 0; i < N; i++) {
//            // print '?'
//            for (int j = 0; j < N - i - 1; j++) {
//                System.out.print(" ");
//            }
//            // print '*'
//            for (int j = 0; j < 2 * i + 1; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }
//}
