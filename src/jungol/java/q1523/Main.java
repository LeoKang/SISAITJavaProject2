package jungol.java.q1523;

import java.util.Scanner;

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
