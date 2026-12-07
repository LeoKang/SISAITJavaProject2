package jungol.java.q29483;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 2. 한형규 ------------------------
        Scanner scanner = new Scanner(System.in);
        System.out.print(scanner.next().length() >= 5 ? "LONG" : "SHORT");

        // 1. ------------------------------
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        System.out.println(str);

        if (str.length() >= 5) {
            System.out.println("LONG");
        } else {
            System.out.println("SHORT");
        }
    }
}
