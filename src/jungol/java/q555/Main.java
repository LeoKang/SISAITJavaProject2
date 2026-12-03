package jungol.java.q555;

// 1. class, main() 생성, 출력문 확인 -> 컴파일 후 결과 확인
// 2. 사용자 입력 처리 후 확인
// 3. 문제 해결

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        System.out.println("q555");
        Scanner sc = new Scanner(System.in);
        char[] ar = new char[10];
        for (int i = 0; i < ar.length; i++) {
            ar[i] = sc.next().charAt(0);
        }

        for (int i = 0; i < ar.length; i++) {
            System.out.print(ar[i]);
        }
    }
}
