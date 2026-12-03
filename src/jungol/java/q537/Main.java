package jungol.java.q537;

// 1. class, main() 생성, 출력문 확인 -> 컴파일 후 결과 확인
// 2. 사용자 입력 처리 후 확인
// 3. 문제 해결

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // step 1.
        System.out.println("q537");
        // step 2.
        Scanner sc = new Scanner(System.in);
        int inp = sc.nextInt();
        System.out.println(inp);
        // step 3.
        int i = 1;
        int sum = 0;
        while(i <= inp) {
            sum = sum + i;  // sum += i;
            i++;
        }
        System.out.println(sum);
    }
}
