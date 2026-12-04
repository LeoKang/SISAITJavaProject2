package jungol.java.q26880;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] ar = new int[5];
        for (int i = 0; i < ar.length; i++) {
            ar[i] = scan.nextInt();
        }

        for (int i = 0; i < ar.length; i++) {
            System.out.print(i + " ");
//            System.out.print(ar[i] + " ");
        }
        System.out.println();

        for (int i = 4; i >= 0; i--) {
//            System.out.println(i + " " + ar[i]);
            System.out.print(ar[i] + " ");
        }
    }
}
