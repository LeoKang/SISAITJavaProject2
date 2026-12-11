package jungol.java.q29487;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();

        System.out.println(s1 + " " + s2);

        if (s1.equals(s2)) {
            System.out.println("SAME");
        } else {
            System.out.println("DIFFERENT");
        }
    }
}
