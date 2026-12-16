package jungol.java.q31833;

import java.util.Scanner;

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int[] values = {sc.nextInt(), sc.nextInt()};
//        func(values);
//        System.out.println(values[0] + " " + values[1]);
//    }
//
//    static void func(int[] values) {
//        if (Integer.compare(values[0], values[1]) == -1) {
//            values[0] = values[0] * 2;
//            values[1] = values[1] / 2;
//        } else {
//            values[1] = values[1] * 2;
//            values[0] = values[0] / 2;
//        }
//    }
//}

public class Main {
    public static int result1(int num1, int num2) {
        if (num1 > num2) {
            return num1 / 2;
        } else {
            return num1 * 2;
        }
    }

    public static int result2(int num1, int num2) {
        if (num2 > num1) {
            return num2 / 2;
        } else {
            return num2 * 2;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        sc.close();
        System.out.println(result1(num1, num2) + " " + result2(num1, num2));
    }
}

//public class Main {
//    static void func(int[] values) {
////        for (int v : values) {
////            System.out.println(v);
////        }
//
//        if (values[0] > values[1]) {
//            values[0] = values[0] / 2;
//            values[1] = values[1] * 2;
//        } else {
//            values[0] = values[0] * 2;
//            values[1] = values[1] / 2;
//        }
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int[] inp = new int[2];
//        for (int i = 0; i < inp.length; i++) {
//            inp[i] = sc.nextInt();
//        }
//
////        for (int v : inp) {
////            System.out.println(v);
////        }
//
//        func(inp);
//
//        for (int v : inp) {
//            System.out.print(v + " ");
//        }
//    }
//}
