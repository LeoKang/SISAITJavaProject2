package jungol.java.q530;

// 1. class, main() 생성, 출력문 확인 -> 컴파일 후 결과 확인
// 2. 사용자 입력 처리 후 확인
// 3. 문제 해결

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        System.out.println("q530");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
//        System.out.println(age);

        if(age >= 20) {
            System.out.println("adult");
        }else{
            System.out.println((20-age) + " years later");
        }
    }
}
