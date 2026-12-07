package jungol.java.q508;

public class Main {
    public static void main(String[] args) {
        String[] ar = {"item", "count", "price",
                "pen", "20", "100",
                "note", "5", "95",
                "eraser", "110", "97"};

        for (int i = 0; i < ar.length; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println();
            }
            System.out.printf("%10s", ar[i]);
        }

        System.out.println("---------------------------");
        // 2. ----------
        System.out.printf("%10s%10s%10s\n", "item", "count", "price");
        System.out.printf("%10s%10s%10s\n", "pen", "20", "100");
        System.out.printf("%10s%10s%10s\n", "note", "5", "95");
        System.out.printf("%10s%10s%10s\n", "eraser", "110", "97");

        // 1. ----------
        System.out.println("      item     count     price");
        System.out.println("       pen        20       100");
        System.out.println("      note         5        95");
        System.out.println("    eraser       110        97");
    }
}
