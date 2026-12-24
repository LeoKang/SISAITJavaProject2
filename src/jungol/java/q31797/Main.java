package jungol.java.q31797;

import java.util.Scanner;

class Battery {
    private int remaining;

    public Battery(int charge) {
        remaining = charge;
    }

    public void use(int amount) {
        remaining -= amount;
    }

    public int getRemaining() {
        return remaining;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int test = 0; test < t; test++) {
            int firstCharge = sc.nextInt();
            int secondCharge = sc.nextInt();
            int used = sc.nextInt();
            Battery first = new Battery(firstCharge);
            Battery second = new Battery(secondCharge);
            first.use(used);
            System.out.println(first.getRemaining() + " " + second.getRemaining());
        }
        sc.close();
    }
}

