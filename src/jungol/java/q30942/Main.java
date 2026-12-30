package jungol.java.q30942;

import java.util.Scanner;

// 이다윤 ---------------------
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        sc.nextLine();
        String key = sc.nextLine();
        int s = sc.nextInt();
        int e = sc.nextInt();
        text = text.substring(s, e);

        if(s == 0 && e == 0 && key.equals(" ")){
            System.out.println("true1");
        } else if(text.equals(key)){
            System.out.println("true2");
        }else{
            System.out.println("false");
        }
    }
}


//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String text = sc.nextLine();
//        String key = sc.nextLine();
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//
////        System.out.println(text.substring(a, b));
//        if (text.substring(a, b).equals(key)) {
//            System.out.println("true");
//        } else {
//            System.out.println("false");
//        }
//    }
//}
