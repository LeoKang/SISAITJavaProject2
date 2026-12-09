package jungol.java.q31846;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
//        System.out.println(a + " " + b);

        a = a + 100;    // 1. (=) a+=100
        b = b % 10;     // 2. (=) b%=10
        System.out.println(a + " " + b);
    }
}
