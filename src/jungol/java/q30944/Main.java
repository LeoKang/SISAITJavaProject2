package jungol.java.q30944;

import java.util.Scanner;

// 문하늘 ------------------------
public class Main {
    static int countVowels(String text) {
        int cnt = 0;
        for (int i = 0; i<text.length(); i++){
//            if(text.charAt(i)=='a'|| text.charAt(i)=='e' || text.charAt(i)=='i' || text.charAt(i)=='o' || text.charAt(i)=='u'){
//                cnt ++;
//            }
            if ("aeiou".indexOf(text.charAt(i)) != -1) {
                cnt++;
            }
        }
        return cnt;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();

        for (int test = 0; test < t; test++) {
            String text = sc.nextLine();
            System.out.println(countVowels(text));
        }
    }
}

// 이다윤 ------------------------
//public class Main {
//    static int countVowels(String text) {
//        String key = "aeiou";
//        int count = 0;
//        for(int i = 0; i < text.length(); i++){
//            for(int j = 0; j < key.length(); j++){
//                if(text.substring(i, i+1).equals(key.substring(j, j+1))){
//                    count++;
//                }
//            }
//        }
//        return count;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int t = sc.nextInt();
//        sc.nextLine();
//
//        for (int test = 0; test < t; test++) {
//            String text = sc.nextLine();
//            System.out.println(countVowels(text));
//        }
//    }
//}

//public class Main {
//    static int countVowels(String text) {
//        char ch[] = {'a', 'e', 'i', 'o', 'u'};
//        int cnt = 0;
//        for (int i = 0; i < ch.length; i++) {
//            for (int j = 0; j < text.length(); j++) {
//                if (ch[i] == text.charAt(j)) {
//                    cnt++;
//                }
//            }
//        }
//
//        return cnt;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int t = sc.nextInt();
//        sc.nextLine();
//
//        for (int test = 0; test < t; test++) {
//            String text = sc.nextLine();
//            System.out.println(countVowels(text));
//        }
//    }
//}