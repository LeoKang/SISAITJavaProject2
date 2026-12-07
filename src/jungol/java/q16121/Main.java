package jungol.java.q16121;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Main m = new Main();
        int a = sc.nextInt();
//        func(a);
        m.func(a);

        int b = sc.nextInt();
//        func(b);
        m.func(b);
    }

    void func(int x) {
        System.out.println("func(" + x + ") called");
    }
}
