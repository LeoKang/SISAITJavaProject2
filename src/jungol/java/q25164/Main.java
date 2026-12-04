package jungol.java.q25164;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[6];

//        a[0] = sc.nextInt();
//        a[1] = sc.nextInt();
//        a[2] = sc.nextInt();
//        a[3] = sc.nextInt();
//        a[4] = sc.nextInt();
//        a[5] = sc.nextInt();

        for (int i = 0; i < 6; i++) {
            a[i] = sc.nextInt();
        }

//        System.out.print(a[0] + " ");
//        System.out.print(a[1] + " ");
//        System.out.print(a[2] + " ");
//        System.out.print(a[3] + " ");
//        System.out.print(a[4] + " ");
//        System.out.print(a[5]);
        for (int i = 0; i < 6; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
