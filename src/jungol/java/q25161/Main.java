package jungol.java.q25161;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // 3. - 2026 시사IT아카데미, 한형규 -----------------------
        String weatherResult = switch (n) {
            case 1 -> "SPRING";
            case 2 -> "SUMMER";
            case 3 -> "AUTUMN";
            case 4 -> "WINTER";
            default -> "UNKNOWN";
        };
        System.out.print(weatherResult);
        System.out.println();

        // 2. -------------------------
        if(n==1) {
            System.out.println("SPRING");
        }else if(n==2) {
            System.out.println("SUMMER");
        }else if(n==3) {
            System.out.println("AUTUMN");
        }else if(n==4) {
            System.out.println("WINTER");
        }else{
            System.out.println("UNKNOWN");
        }

        // 1. -------------------------
        switch (n) {
            case 1:
                System.out.println("SPRING");
                break;
            case 2:
                System.out.println("SUMMER");
                break;
            case 3:
                System.out.println("AUTUMN");
                break;
            case 4:
                System.out.println("WINTER");
                break;
            default:
                System.out.println("UNKNOWN");
                break;
        }
    }
}
