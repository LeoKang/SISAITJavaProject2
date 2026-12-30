package jungol.java.q31876;

import java.util.Scanner;

class Gauge {
    private int value;

    public Gauge(int value) {
        this.value = value;
    }

    public void add(int amount) {
        value += amount;
    }

    public int getValue() {
        return value;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();
            // 위의 순서대로 객체를 다루고 결과를 출력하시오.
            Gauge first = new Gauge(a);
            Gauge second = first;
            second.add(x);
            second = new Gauge(b);
            second.add(y);
            System.out.println(first.getValue() + " " + second.getValue());
        }
    }
}
