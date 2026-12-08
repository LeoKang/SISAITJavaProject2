package jungol.java.q31855;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int num = 1;
        Scanner sc = new Scanner(System.in);
        int inp = sc.nextInt();

        for (int i = 0; i < inp; i++) {
            for (int j = 0; j < inp; j++) {
//                System.out.print("(" + i + ", " + j + ")");
                System.out.print(num + " ");
                num = num + 1;
            }
            System.out.println();
        }
    }
}
