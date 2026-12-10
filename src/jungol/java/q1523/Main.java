package jungol.java.q1523;

import java.util.Scanner;

//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        int height = scanner.nextInt();
//        int type = scanner.nextInt();
//        if (height > 100) {
//            printError();
//        } else {
//            switch (type) {
//                case 1 -> printType1(height);
//                case 2 -> printType2(height);
//                case 3 -> printType3(height);
//                default -> printError();
//            }
//        }
//    }
//
//    static void printType1(int height) {
//        StringBuffer stringBuffer = new StringBuffer(height);
//        for (int i = 0; i < height; i++) {
//            stringBuffer.append("*");
//            System.out.printf("%s%n", stringBuffer);
//        }
//    }
//
//    static void printType2(int height) {
//        StringBuffer stringBuffer = new StringBuffer(height);
//        for (int i = 0; i < height; i++) {
//            stringBuffer.append("*");
//        }
//        for (int i = 0; i < height; i++) {
//            System.out.printf("%s%n", stringBuffer);
//            stringBuffer.delete(0, 1);
//        }
//    }
//
//    static void printType3(int height) {
//        StringBuffer stringBuffer = new StringBuffer(height);
//        for (int i = 0; i < height * 2 - 1; i++) {
//            stringBuffer.append(" ");
//        }
//        int startPoint = height - 1;
//        int endPoint = height;
//        StringBuilder star = new StringBuilder("*");
//
//        for (int i = 0; i < height; i++) {
//            System.out.println(stringBuffer.replace(startPoint, endPoint, star.toString()));
//            star.append("*").append("*");
//            startPoint--;
//            endPoint++;
//        }
//    }
//
//    static void printError() {
//        System.out.println("INPUT ERROR!");
//    }
//}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        if ((0 > n || n > 100) || (1 > m || m > 3)) {
            System.out.println("INPUT ERROR!");
        } else {
            switch (m) {
                case 1:
                    for (int i = 0; i < n; i++) {
                        for (int j = 0; j < i + 1; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;
                case 2:
                    for (int i = 0; i < n; i++) {
                        for (int j = 0; j < n - i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;
                case 3:
                    for (int i = 0; i < n; i++) {
                        // print '!'
                        for (int j = 0; j < n - i - 1; j++) {
                            System.out.print(" ");
                        }
                        // print '*'
                        for (int j = 0; j < 2 * i + 1; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;
            }
        }
    }
}
