package jungol.java.q29489;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inp = sc.next();

// 2. ----------------------------------------------
//                Scanner sc = new Scanner(System.in);
//                String a = sc.next();
//
//                while(a.length() > 0) {
//                    System.out.println(a);
//                    a = a.substring(1);
//                }
//            }
//        }

        // 1. ---------------------------------------

//        System.out.println(inp.substring(0));
//        System.out.println(inp.substring(1));
//        System.out.println(inp.substring(2));
//        System.out.println(inp.substring(3));

        for (int i = 0; i < inp.length(); i++) {
            System.out.println(inp.substring(i));
        }
    }
}
