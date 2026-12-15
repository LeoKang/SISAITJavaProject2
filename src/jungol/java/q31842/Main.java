package jungol.java.q31842;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ar = new int[10];
        for (int i = 0; i < ar.length; i++) {
            ar[i] = sc.nextInt();
        }

//        for (int i = 0; i < ar.length; i++) {
//            System.out.print(ar[i] + " ");
//        }

        int three = 0, five = 0;
        for (int i = 0; i < ar.length; i++) {
            if (ar[i] % 3 == 0) {
                three++;
            }
            if (ar[i] % 5 == 0) {
                five++;
            }
        }
        System.out.println("Multiples of 3 : " + three);
        System.out.println("Multiples of 5 : " + five);
    }
}
