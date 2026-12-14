package jungol.java.q31831;

import java.util.Scanner;

public class Main {
    static double power(int a, int b) {
        double ret = (double) a;

        if (b == 0) {
            ret = 1;
        } else {
            for (int i = 1; i < b; i++) {
                ret *= a;
            }
        }

        return ret;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

//        Math.pow();

        double ret = power(a, b);
        System.out.printf("%d\n", (int)ret);    // X
        System.out.printf("%.0f\n", ret);       // O
    }
}
