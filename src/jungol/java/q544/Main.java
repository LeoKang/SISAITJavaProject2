package jungol.java.q544;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Scanner 선언
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        System.out.println(n);

        int sum = 0;
        // loop
        for (int i = n; i <= 100; i++) {
            sum += i;   // sum = sum + i;
        }

        // sum 출력
        System.out.println(sum);
    }
}
