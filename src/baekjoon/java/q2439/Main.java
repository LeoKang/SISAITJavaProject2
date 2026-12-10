package baekjoon.java.q2439;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
//        System.out.println(N);

        for (int i = 0; i < N; i++) {// row
            // ' ' 출력
            for (int j = 0; j < N - i - 1; j++) {
                System.out.print('!');
            }

            // '*' 출력
            for (int j = 0; j <= i; j++) {    // col
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
