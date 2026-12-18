package jungol.java.q31856;

import java.util.Scanner;

public class Main {

    static int squareDifference(int a, int b) {
        int max = Math.max(a, b);
        int min = Math.min(a, b);

        return max * max - (int)Math.pow(min, 2);
    }

    public static void main(String[] args) {
        // Scanner
        Scanner sc = new Scanner(System.in);
        // a
        int a = sc.nextInt();
        // b
        int b = sc.nextInt();

        // squareDifference(a, b);
        int ret = squareDifference(a, b);
        System.out.println(ret);
    }
}
