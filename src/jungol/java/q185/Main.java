package jungol.java.q185;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String str = sc.next();
        char word = sc.next().charAt(0);
        int index = 0;

        index = str.indexOf(word);
        System.out.println(index == -1 ? "No" : index);
    }
}

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String a = sc.next();
//        char b = sc.next().charAt(0);
//
//        boolean find = false;
//
//        for (int i = 0; i < a.length(); i++) {
//            if (a.charAt(i) == b) {
//                System.out.print(i);
//                find = true;
//                break;
//            }
//        }
//
//        if (find == false) {
//            System.out.print("No");
//        }
//
//
//        // ------------------------------------
//        Scanner sc = new Scanner(System.in);
//        String word = sc.next();
//        char ch = sc.next().charAt(0);
////        System.out.println(word + " " + ch);
//
//        int idx = -1;
//        for (int i = 0; i < word.length(); i++) {
//            if (word.charAt(i) == ch) {
//                idx = i;
//                break;
//            }
//        }
//
//        if (idx == -1) {
//            System.out.println("No");
//        } else {
//            System.out.println(idx);
//        }
//    }
//}
