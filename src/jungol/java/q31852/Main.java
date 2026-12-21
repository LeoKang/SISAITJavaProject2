package jungol.java.q31852;

import java.util.Scanner;

// 강윤서 -----------------------------
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String number = "0123456789";

        for (int i = 0; i < a.length(); i++) {
            String text = a.substring(i, i + 1);

            if (upper.indexOf(text) != -1) {
                int index = upper.indexOf(text);
                System.out.print(lower.substring(index, index + 1));
            } else if (lower.indexOf(text) != -1) {
                System.out.print(text);
            } else if (number.indexOf(text) != -1) {
                System.out.print(text);
            }
        }
    }
}

// 이다윤 ------------------------------
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String str = sc.next();
//        str = str.toLowerCase();
//        StringBuilder result = new StringBuilder();
//
//        for (int i = 0; i < str.length(); i++) {
//            char index = str.charAt(i);
//
//            if ((index >= 48 && index <= 57) || (index >= 97 && index <= 122)) {
//                result.append(index);
//            }
//        }
//        System.out.println(result);
//    }
//}

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String inp = sc.next();
//        inp = inp.toLowerCase();
//        for (int i = 0; i < inp.length(); i++) {
//            char c = inp.charAt(i);
//            if(Character.isAlphabetic(c)) {      // 영문자인 경우
//                System.out.print(c);
//            }else if(Character.isDigit(c)) {    // 숫자인 경우
//                System.out.print(c);
//            }
//        }
//    }
//}
