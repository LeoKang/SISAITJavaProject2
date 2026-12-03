package jungol.java.q26183;

// 1. class, main() 생성, 출력문 확인 -> 컴파일 후 결과 확인
// 2. 사용자 입력 처리 후 확인
// 3. 문제 해결

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            int score = sc.nextInt();

//            if (score >= -10 && score <= 10){
                if (score > 0) {
                    System.out.println("Positive");
                } else if (score < 0){
                    System.out.println("Negative");
                }
                else{
                    break;
                }
//            }
        }
    }
}

/*
public class Main {
    public static void main() {
//        System.out.println("q26183");
        Scanner sc = new Scanner(System.in);

//        while(true)
        for (; ; ) {
            int N = sc.nextInt();
//            System.out.println(N);
            if (N == 0) break;
            if (N > 0)
                System.out.println("Positive");
            else
                System.out.println("Negative");
        }
    }
}
*/