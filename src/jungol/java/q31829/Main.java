package jungol.java.q31829;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ar = new int[100];

        int max = -1000;    // Integer.MAX_VALUE
        int min = 1000;
        for (int i = 0; i < ar.length; i++) {
            ar[i] = sc.nextInt();
            if (ar[i] == 999) break;
            //max, min
            if (ar[i] > max) max = ar[i];
            if (ar[i] < min) min = ar[i];
        }
        System.out.println("max : " + max);
        System.out.println("min : " + min);
    }
}
