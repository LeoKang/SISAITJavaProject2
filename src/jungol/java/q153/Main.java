package jungol.java.q153;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] arr = new int[100];
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            int inputNum = scanner.nextInt();
            if (inputNum == -1) {
                break;
            }
            arr[i] = inputNum;
            count++;
        }

        for (int i = (count < 3) ? 0 : (count - 3); i < count; i++) {
            System.out.printf("%d ", arr[i]);
        }
    }
}


// 이다윤 - ------------------------------------
//public static void main(String[] args) {
//    Scanner sc = new Scanner(System.in);
//    int[] arr = new int[100];
//    int cnt = 0;
//    for (int i = 0; i < arr.length; i++) {
//        arr[i] = sc.nextInt();
//        cnt++;
//        if (arr[i] == -1) {
//            cnt--;
//            break;
//        }
//    }
//    if (cnt >= 3) {
//        System.out.print(arr[cnt - 3] + " " + arr[cnt - 2] + " " + arr[cnt - 1]);
//    } else {
//        for (int j = 0; j < cnt; j++) {
//            System.out.print(arr[j] + " ");
//        }
//    }
//}

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int[] inp = new int[3];
//        int idx = 0;
//
//        while (true) {
//            int n = sc.nextInt();
//            if (n == -1) break;
//            else {
//                inp[idx++] = n;
//            }
//
//            if (inp[idx - 1] == -1) {
//                idx--;
//                break;
//            }
//            if (idx == inp.length) {
//                idx = 0;
//            }
//        }
//
//        for (int i = 0; i < 3; i++) {
//            if (inp[idx] != 0) {
//                System.out.print(inp[idx] + " ");
//            }
//            if (idx == 2) {
//                idx = 0;
//            } else {
//                idx++;
//            }
//        }
//    }
//}
