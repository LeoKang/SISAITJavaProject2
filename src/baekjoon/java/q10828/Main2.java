package baekjoon.java.q10828;

import java.util.Scanner;
import java.util.Stack;

//public interface Stack {
//    void push(int item);
//    int pop();
//}
//
//class arrStack implements Stack {
//    private int top;
//    private int stackSize;
//    private int[] itemArr;
//
//    public arrStack(int stackSize) {
//        top=-1;
//        this.stackSize=stackSize;
//        itemArr=new int[this.stackSize];
//    }
//    public boolean isEmpty() {
//        return (top ==-1);
//    }
//    public boolean isFull() {
//        return (top==this.stackSize-1);
//    }
//    @Override
//    public void push(int item) {
//        if(isFull()) {
//            System.out.println("Stack is full");
//        } else {
//            itemArr[++top] =item;
//        }
//    }
//    @Override
//    public int pop() {
//        if(isEmpty()) {
//            System.out.println("Stack is Empty!");
//            return 0;
//        } else {
//            return itemArr[top--];
//        }
//    }


//public class Main {
//    public static void main(String[] args) {
//        HStack hstack = new HStack();
//
//        Scanner scanner = new Scanner(System.in);
//        int limit = scanner.nextInt();
//        for (int i = 0; i < limit; i++) {
//            String command = scanner.next();
//            switch (command) {
//                case "push" :
//                    hstack.push(scanner.nextInt());
//                    break;
//                case "pop" :
//                    System.out.println(hstack.isEmpty() ? -1 : hstack.pop());
//                    break;
//                case "size" :
//                    System.out.println(hstack.size());
//                    break;
//                case "empty" :
//                    System.out.println(hstack.isEmpty() ? 1 : 0);
//                    break;
//                case "top" :
//                    System.out.println(hstack.isEmpty() ? -1 : hstack.peek());
//                    break;
//            }
//        }
//    }
//}

//class HStack {
//    List<Integer> list = new ArrayList<>();
//
//    void push(int num) {
//        // 배열 마지막 인덱스에 삽입
//        list.add(num);
//    }
//
//    int pop() {
//        // 배열 마지막 인덱스에서 추출 후 삭제 (return int)
//        int lastIndex = list.size() - 1;
//        int lastNum = list.get(lastIndex);
//        list.remove(lastIndex);
//        return lastNum;
//    }
//
//    int size() {
//        // 배열 길이 (return int)
//        return list.size();
//    }
//
//    boolean isEmpty() {
//        // 배열이 비어있는가 (return boolean)
//        return list.isEmpty();
//
//    }
//
//    int peek() {
//        // 배열 마지막 인덱스 추출 (return int)
//        return list.getLast();
//    }
//}

//class SJStack {
//    private int[] ar;
//    private int top;
//
//    public SJStack() {
//        ar = new int[100];
//        top = -1;
//    }
//
//    public void push(int v) {
//        ar[++top] = v;
//    }
//
//    public int pop() {
//        return ar[top--];
//    }
//
//    public int size() {
//        return top + 1;
//    }
//
//    public boolean isEmpty() {
//        if (top == -1) {
//            return true;
//        } else {
//            return false;
//        }
//    }
//
//    public int peek() {
//        return ar[top];
//    }
//}

//public class Main2 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
////        Stack<Integer> stk = new Stack<Integer>();
//        SJStack stk = new SJStack();
//        int N = sc.nextInt();
//        for (int t = 0; t < N; t++) {
//            String cmd = sc.next();
////            System.out.println(cmd);
//
//            switch (cmd) {
//                case "push":
//                    int i = sc.nextInt();
//                    stk.push(i);
//                    break;
//                case "pop":
//                    if (stk.isEmpty()) {
//                        System.out.println(-1);
//                    } else {
//                        System.out.println(stk.pop());
//                    }
//                    break;
//                case "size":
//                    System.out.println(stk.size());
//                    break;
//                case "empty":
//                    if (stk.isEmpty()) {
//                        System.out.println(1);
//                    } else {
//                        System.out.println(0);
//                    }
//                    break;
//                case "top":
//                    if (stk.isEmpty()) {
//                        System.out.println(-1);
//                    } else
//                        System.out.println(stk.peek());
//                    break;
//            }
//        }
//    }
//}
