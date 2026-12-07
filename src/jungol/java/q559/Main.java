package jungol.java.q559;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        System.out.println(n1 + " " + n2);

        double[] score = {
                85.6, 79.5, 83.1,
                80.0, 78.2, 75.0
        };

        double[] score2 = new double[6];
        score2[0] = 85.6;
        score2[1] = 79.5;
        score2[2] = 83.1;
        score2[3] = 80.0;
        score2[4] = 78.2;
        score2[5] = 75.0;

//        System.out.println(score[n1-1]);
//        System.out.println(score[n2-1]);
        System.out.println(score[n1 - 1] + score[n2 - 1]);
    }
}
