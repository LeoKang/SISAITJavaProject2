package jungol.java.q26277;

import java.util.Scanner;

/*
1 100
1 250
2 500
2 50
1 25

ret : 325
 */

public class Main {
    static int balance = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            int type = sc.nextInt();
            int money = sc.nextInt();

            if (type == 1) {
                deposit(money);
            } else {
                withdraw(money);
            }
        }

        System.out.println(balance);
    }

    static void deposit(int money) {
        // money를 balance에 더하는 코드 작성
        balance += money;
    }

    static void withdraw(int money) {
        // balance가 money 이상일 때만 balance에서 money를 뺀다.
        if (balance - money >= 0)
            balance -= money;
    }
}