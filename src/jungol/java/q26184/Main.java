package jungol.java.q26184;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String pwd = sc.next();
        for (;;) {
            String userPwd = sc.next();

            if (pwd.equals(userPwd)) {
                System.out.println("Correct");
                break;
            } else {
                System.out.println("Wrong");
            }
        }


        // 1. ---------------------------------
//        int pwd = sc.nextInt();
//        while (true) {
//            int userPwd = sc.nextInt();
//
//            if (pwd == userPwd) {
//                System.out.println("Correct");
//                break;
//            } else {
//                System.out.println("Wrong");
//            }
//        }
    }
}
