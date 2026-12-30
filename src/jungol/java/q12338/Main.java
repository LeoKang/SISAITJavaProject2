package jungol.java.q12338;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();

        int mul = 1;
        if (A > B) {
            mul = -1;
        }

        for (int i = A; i <= B; i+= mul) {
            for (int j = 1; j <= 9; j++) {
                System.out.println(i + " * " + j + " = " + (i * j));
            }
            System.out.println();
        }
    }
}


// 한형규
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        int a = scanner.nextInt();
//        int b = scanner.nextInt();
//        for (int i = a; (b > a) ? (i <= b) : (i >= b); i = (b > a) ? (i + 1) : (i - 1)) {
//            for (int j = 1; j <= 9; j++) {
//                System.out.printf("%d * %d = %d%n", i, j, i * j);
//            }
//            System.out.println();
//        }
//    }
//}

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int A = sc.nextInt();
//        int B = sc.nextInt();
//
//        if (A < B) {
//            for (int i = A; i <= B; i++) {
//                for (int j = 1; j <= 9; j++) {
//                    System.out.println(i + " * " + j + " = " + (i * j));
//                }
//                System.out.println();
//            }
//        } else {
//            for (int i = A; i >= B; i--) {
//                for (int j = 1; j <= 9; j++) {
//                    System.out.println(i + " * " + j + " = " + (i * j));
//                }
//                System.out.println();
//            }
//        }
//    }
//}
