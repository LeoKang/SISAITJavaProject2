package jungol.java.q534;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       // short
        char c2 = sc.next().charAt(0);

       // long
//       String str = sc.next();
//       System.out.println(str);
//       char c = str.charAt(0);
//       System.out.println(c);

        // if ~ else
        if(c2 == 'A') {
            System.out.println("Excellent");
        }else if(c2 == 'B') {
            System.out.println("Good");
        }else if(c2 == 'C') {
            System.out.println("Usually");
        }else if(c2 == 'D') {
            System.out.println("Effort");
        }else if(c2 == 'F') {
            System.out.println("Failure");
        }else{
            System.out.println("error");
        }

        // switch ~ case
        switch(c2) {
            case 'A':
                System.out.println("Excellent");
                break;
            case 'B':
                System.out.println("Good");
                break;
            case 'C':
                System.out.println("Usually");
                break;
            case 'D':
                System.out.println("Effort");
                break;
            case 'F':
                System.out.println("Failure");
                break;
            default:
                System.out.println("error");

        }
    }
}
