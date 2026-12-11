package jungol.java.q31813;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        String[] str = {">", "<", ">=", "<="};
        boolean[] bl = {a > b, a < b, a >= b, a <= b};
        for (int i = 0; i < 4; i++) {
            System.out.printf("%d %s %d --- %b\n", a, str[i], b, bl[i]);
        }
    }
}

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//
//        System.out.println(a + " > " + b + " --- " + (a > b));
//        System.out.printf("%d < %d --- %b\n", a, b, (a < b));
//        System.out.println(a + " >= " + b + " --- " + (a >= b));
//        System.out.println(a + " <= " + b + " --- " + (a <= b));
//    }
//}
