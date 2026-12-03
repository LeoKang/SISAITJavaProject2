package jungol.java.q29481;

// 1. class, main() 생성, 출력문 확인 -> 컴파일 후 결과 확인
// 2. 사용자 입력 처리 후 확인
// 3. 문제 해결

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        System.out.println("q29481");
        Scanner sc = new Scanner(System.in);
        String str1 = sc.next();
        String str2 = sc.next();
//        System.out.println(str1);
//        System.out.println(str2);

        // 3.
        System.out.println(str1 + str2);

        // 1.
        System.out.print(str1);
        System.out.print(str2);
        System.out.println();

        // 2.
        System.out.printf("%s%s\n", str1, str2);
    }
}
