package jungol.java.q29493;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.next();
        String str2 = sc.next();
//        System.out.println(str1 + " " + str2);
//        System.out.println(str1.compareTo(str2));

        if (str1.compareTo(str2) > 0) {
            System.out.println(str2);
        } else if (str1.compareTo(str2) < 0) {
            System.out.println(str1);
        } else {
            System.out.println(str1 + " " + str2);
        }
    }
}
