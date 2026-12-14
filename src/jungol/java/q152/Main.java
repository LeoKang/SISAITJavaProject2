package jungol.java.q152;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] inp = new int[10];
        for (int i = 0; i < inp.length; i++) {
            inp[i] = sc.nextInt();
        }

//        for (int i = 0; i < inp.length; i++) {
//            System.out.print(inp[i] + " ");
//        }

        int odd = 0;
        int even = 0;
        for (int i = 0; i < inp.length; i++) {
            if (i % 2 == 0) {   // 홀수 번 째
                odd += inp[i];
            } else {            //짝수 번 째
                even += inp[i];
            }
        }
        System.out.println("odd : " + odd);
        System.out.println("even : " + even);
    }
}
