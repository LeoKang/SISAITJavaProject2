package jungol.java.q31858;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int target = sc.nextInt();
        int[] ar = new int[n];
        for (int i = 0; i < ar.length; i++) {
            ar[i] = sc.nextInt();
        }

        int cnt = 0;
        int loc = -1;
        for (int i = 0; i < ar.length; i++) {
            if (ar[i] == target) {
                cnt++;
                loc = i;
            }
        }
        System.out.println(cnt + " " + loc);
    }
}
