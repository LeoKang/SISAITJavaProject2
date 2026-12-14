package baekjoon.java.q10871;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int X = sc.nextInt();
        int[] A = new int[N];
        for (int i = 0; i < A.length; i++) {
            A[i] = sc.nextInt();
        }

//        System.out.println(N + " " + X);
//        for (int i = 0; i < A.length; i++) {
//            System.out.print(A[i] + " ");
//        }

        for (int i = 0; i < A.length; i++) {
            if (A[i] < X) {
                System.out.print(A[i] + " ");
            }
        }
    }
}
