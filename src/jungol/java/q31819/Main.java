package jungol.java.q31819;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// 한형규 --------------------------------
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        List<String> jungol = new ArrayList<>(List.of("J", "U", "N", "G", "O", "L"));
//        int index = jungol.indexOf(scanner.next());
//
//        System.out.print(index != -1 ? index : "none");
//    }
//}

// 이다윤 ---------------------------------
//public class Main{
//    static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        String[] arr = {"J", "U", "N", "G", "O", "L"};
//
//        String str = sc.next();
//        int idx = -1;
//        for(int i = 0; i < arr.length; i++){
//            if(str.equals(arr[i])){
//                idx = i;
//            }
//        }
//        if(idx >= 0){
//            System.out.println(idx);
//        }else{
//            System.out.println("none");
//        }
//    }
//}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] str = {"J", "U", "N", "G", "O", "L"};
        String inp = sc.next();
//        System.out.println(inp);

        boolean eq = false;
        for (int i = 0; i < str.length; i++) {
            if (inp.equals(str[i])) {
                eq = true;
                System.out.println(i);
            }
        }

        if (eq == false) {
            System.out.println("none");
        }
    }
}
