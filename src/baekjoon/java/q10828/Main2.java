package baekjoon.java.q10828;

import java.util.Scanner;
import java.util.Stack;

class SJStack {
    private int[] ar;
    private int top;

    public SJStack() {
        ar = new int[100];
        top = -1;
    }

    public void push(int v) {
        ar[++top] = v;
    }

    public int pop() {
        return ar[top--];
    }

    public int size() {
        return top + 1;
    }

    public boolean isEmpty() {
        if (top == -1) {
            return true;
        } else {
            return false;
        }
    }

    public int peek() {
        return ar[top];
    }
}

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        Stack<Integer> stk = new Stack<Integer>();
        SJStack stk = new SJStack();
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
                    if (stk.isEmpty()) {
                        System.out.println(-1);
                    } else
                        System.out.println(stk.peek());
                    break;
            }
        }
    }
}
