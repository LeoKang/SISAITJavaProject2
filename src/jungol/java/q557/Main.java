package jungol.java.q557;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 10; i++) {
            char c = sc.next().charAt(0);
            if (i == 0 || i == 3 || i == 6) {
                System.out.print(c + " ");
            }
        }

// 1. --------------------------------------
//        Scanner sc = new Scanner(System.in);
        char[] charr = new char[10];
        for (int i = 0; i < charr.length; i++) {
            charr[i] = sc.next().charAt(0);
        }

//        for (int i = 0; i < charr.length; i++) {
//            System.out.print(charr[i] + " ");
//        }
        System.out.print(charr[0] + " ");
        System.out.print(charr[3] + " ");
        System.out.print(charr[6]);
    }
}
