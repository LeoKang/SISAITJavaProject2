package jungol.java.q31816;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cnt = 0;
        int sum = 0;
        //for(;;) {
        while (true) {
            int num = sc.nextInt();
            if (num < 0 || 100 < num) {
                break;
            }
            cnt++;
            sum += num;
        }
        System.out.println("sum : " + sum);
        System.out.printf("avg : %.1f\n", (double) sum / cnt);
    }
}
