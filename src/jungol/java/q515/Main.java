package jungol.java.q515;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
//        System.out.println(num1 + " " + num2);

        // 1. print, println()
        System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));

        // 2. printf()
        System.out.printf("%d / %d = %d\n", num1, num2, num1 / num2);
    }
}
