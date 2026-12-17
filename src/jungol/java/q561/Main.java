package jungol.java.q561;

// Scanner 선언

// int[] ar = new int[10];


// int max = 0, min = 10000
// if()

// print();

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ar = new int[10];
        for (int i = 0; i < ar.length; i++) {
            ar[i] = sc.nextInt();
        }

        for (int i = 0; i < ar.length; i++) {
            System.out.print(ar[i] + " ");
        }

        int min = 10000, max = 0;
        for (int v : ar) {
            if (v < 100) {
                if (v > max) {
                    max = v;
                }
            }
        }

        for (int v : ar) {
            if (v >= 100) {
                if (v < min) {
                    min = v;
                }
            }
        }

        if (max == 0)
            max = 100;
        if (min == 10000)
            min = 100;

        System.out.println(max + " " + min);
    }
}
