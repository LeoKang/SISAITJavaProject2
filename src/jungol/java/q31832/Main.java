package jungol.java.q31832;

import java.util.Scanner;

//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        int a = scanner.nextInt();
//        String op = scanner.next();
//        int b = scanner.nextInt();
//        int result = calculate(a, op, b);
//
//        System.out.printf("%d %s %d = %d", a, op, b, result);
//    }
//
//    static int calculate(int a, String op, int b) {
//        return switch (op) {
//            case "+" -> a + b;
//            case "-" -> a - b;
//            case "*" -> a * b;
//            case "/" -> a / b;
//            default -> 0;
//        };
//    }
//}

public class Main {
    static int calculate(int a, String op, int b) {
        int res = 0;
        if (op.equals("+")) {
            res = a + b;
        } else if (op.equals("-")) {
            res = a - b;
        } else if (op.equals("*")) {
            res = a * b;
        } else if (op.equals("/")) {
            res = a / b;
        } else {
            res = 0;
        }

        return res;
    }

    public static void main(String[] args) {
        // 사용자 입력 처리
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        String op = sc.next();
        int b = sc.nextInt();
        System.out.println(a + " " + op + " " + b);

        // calculate()
        int res = calculate(a, op, b);

        // print result
        System.out.println(a + " " + op + " " + b + " = " + res);
    }
}
