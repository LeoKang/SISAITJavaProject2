package jungol.java.q31811;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//        if ("M".equals(mf)) {
//            System.out.println(age >= 18 ? "MAN" : "BOY");
//        } else if ("F".equals(mf)) {
//            System.out.println(age >= 18 ? "WOMAN" : "GIRL");
//        }

        // 3. ----------------------------------
//        Scanner sc = new Scanner(System.in);
//        String gender = sc.next();
//        int age = sc.nextInt();
//
//        if(gender.equals("M")){
//            String isMan = (age >= 18) ? "MAN" : "BOY";
//            System.out.println(isMan);
//        }else{
//            String isWoman = (age >= 18) ? "WOMAN" : "GIRL";
//            System.out.println(isWoman);
//        }

        // 2. -------------------------------------
//        Scanner scanner = new Scanner(System.in);
//        String gender = scanner.next();
//        boolean isAdult = scanner.nextInt() >= 18;
//
//        System.out.printf(switch (gender) {
//            case String g when g.equals("M") && isAdult -> "MAN";
//            case String g when g.equals("F") && isAdult -> "WOMAN";
//            case String g when g.equals("M") -> "BOY";
//            default -> "GIRL";
//        });

        // 1. ----------------------------------
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int age = sc.nextInt();
//        System.out.println(str + " " + age);

//        if(str == "M") {
        if (str.equals("M")) {
            if (age >= 18) {
                System.out.println("MAN");
            } else {
                System.out.println("BOY");
            }
        } else { // "F"
            if (age >= 18) {
                System.out.println("WOMAN");
            } else {
                System.out.println("GIRL");
            }
        }
    }
}
