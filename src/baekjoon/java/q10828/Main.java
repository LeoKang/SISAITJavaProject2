package baekjoon.java.q10828;

import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stk = new Stack<Integer>();
        int N = sc.nextInt();
        for (int t = 0; t < N; t++) {
            String cmd = sc.next();
//            System.out.println(cmd);

            switch (cmd) {
                case "push":
                    int i = sc.nextInt();
                    stk.push(i);
                    break;
                case "pop":
                    if (stk.isEmpty()) {
                        System.out.println(-1);
                    } else {
                        System.out.println(stk.pop());
                    }
                    break;
                case "size":
                    System.out.println(stk.size());
                    break;
                case "empty":
                    if (stk.isEmpty()) {
                        System.out.println(1);
                    } else {
                        System.out.println(0);
                    }
                    break;
                case "top":
                    if(stk.isEmpty()) {
                        System.out.println(-1);
                    }else
                        System.out.println(stk.peek());
                    break;
            }
        }
    }
}
