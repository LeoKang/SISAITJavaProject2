package jungol.java.q26830;

import java.util.Arrays;
import java.util.Scanner;

//한형규 ---------------------------------
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        int max = Math.max(a, Math.max(b, c));
        int min = Math.min(a, Math.min(b, c));
        int middle = (a + b + c) - (max + min);
        System.out.print(max + " " + middle + " " + min);
    }
}

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int[] inp = new int[3];
//        for (int i = 0; i < inp.length; i++) {
//            inp[i] = sc.nextInt();
//        }
////        for (int i = 0; i < inp.length; i++) {
////            System.out.print(inp[i] + " ");
////        }
////        System.out.println();
//        Arrays.sort(inp);
////        for (int i = 0; i < inp.length; i++) {
////            System.out.print(inp[i] + " ");
////        }
//
//        System.out.print(inp[2] + " " + inp[1] + " " + inp[0]);
//    }
//}
