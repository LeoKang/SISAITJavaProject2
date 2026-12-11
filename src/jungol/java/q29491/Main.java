package jungol.java.q29491;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();

        int i = str.length();

        if (str.substring(0, 1).equals("@") ||
                str.substring(i - 1, i).equals("@") ||
                !str.contains("@")) {
            System.out.println("NO");
        } else {
            System.out.println("YES");
        }
    }
}

//2. ----------------------------
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String a = sc.next();
//
//        int value = a.indexOf("@");
//
//        if (value > 0 && value < a.length() - 1) {
//            System.out.print("YES");
//        } else {
//            System.out.print("NO");
//        }
//
//        sc.close();
//    }
//}

// 1. --------------------------------------
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String inp = sc.next();
//
//        boolean bGol = false;
//        for (int i = 1; i < inp.length() - 1; i++) {
//            if (inp.charAt(i) == '@') {
//                bGol = true;
//            }
//        }
//        if (bGol == false) {
//            System.out.println("NO");
//        } else {
//            System.out.println("YES");
//        }
//    }
//}
