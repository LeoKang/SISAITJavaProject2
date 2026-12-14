package ex.baseball;

/*
야구게임
1. 정수 난수 3개 발생
(중복 불가)

2. 게임 시작
- 3 strike가 될 때까지 사용자 입력을 반복
 */

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class BaseballMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        1. 정수 난수 3개 발생 ( 중복 불가 )
        int[] answer = new int[3];
        for (int i =0;i<answer.length; i++){
            answer[i] = (int)(Math.random()*10)+1;

            for(int j = 0; j<i; j++){
                if(answer[i]== answer[j]){
                    i--;
                    break;
                }
            }
        }
        System.out.println(Arrays.toString(answer));

        // 2. 2단계 게임 시작
        int[] num = new int[3];
        while (true){
            int strike = 0;
            int ball = 0;
            // 2-1. 사용자 입력값 3개 num 배열에 저장
            for (int i =0; i<num.length; i++){
                num[i] = sc.nextInt();
            }
            // 3-1. answer 과  num 값 비교하기
            for (int i = 0; i<num.length; i++){
                for (int j = 0; j<answer.length; j++){
                    // 3-2. 위치 동일 (strike ++) 숫자만 포함 (ball++)
                    if(num[i]==answer[j]){
                        if (i==j){
                            strike++;
                        }else {
                            ball++;
                        }
                    }
                }
            }
            // 3. 3strike 게임 끝
            System.out.println("strike : "+strike+" ball :"+ball);
            if(strike == 3){
                System.out.println("3 strike 정답");
                break;
            }
        }
    }
}


//public class BaseballMain {
//    public static void main(String[] args) {
//        playGame();
//    }
//
//    static void playGame() {
//        int[] systemNumbers = createRandomNumbers();
////        System.out.println("SystemNumbers: " + Arrays.toString(systemNumbers) + "\n");
//
//        int strikeCount = 0;
//        int ballCount = 0;
//        while (strikeCount < 3) {
//            System.out.print("3개의 숫자를 입력하세요: ");
//            int[] gamerNumbers = createGamerNumbers();
//
//            for (int i = 0; i < systemNumbers.length; i++) {
//                for (int j = 0; j < gamerNumbers.length; j++) {
//                    if (systemNumbers[i] == gamerNumbers[j] && i == j) {
//                        strikeCount++;
//                    } else if (systemNumbers[i] == gamerNumbers[j]) {
//                        ballCount++;
//                    }
//                }
//            }
//            System.out.println("strike: " + strikeCount + ", ball: " + ballCount);
//        }
//    }
//
//    static int[] createGamerNumbers() {
//        Scanner scanner = new Scanner(System.in);
//        int[] arr = new int[3];
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = scanner.nextInt();
//        }
//        return arr;
//    }
//
//    static boolean isDuplication(int[] arr, int randomNum) {
//        for (int nowNum : arr) {
//            if (nowNum == randomNum) {
//                return true;
//            }
//        }
//        return false;
//    }
//
//    static int[] createRandomNumbers() {
//        int[] arr = new int[3];
//        Random random = new Random();
//
//        for (int i = 0; i < arr.length; i++) {
//            int randomNum = random.nextInt(9) + 1;
//            if (isDuplication(arr, randomNum)) {
//                i--;
//            } else {
//                arr[i] = randomNum;
//            }
//        }
//        return arr;
//    }
//}

//import java.util.Random;
//import java.util.Scanner;
//
//public class BaseballMain {
//    public static void main(String[] args) {
//        Random random = new Random();
//        int[] answer = new int[3];
//
//        // 1.--------------------------------------
//        boolean eq;
//        do {
//            eq = false;
//            for (int i = 0; i < answer.length; i++) {
//                answer[i] = random.nextInt(9) + 1;
//            }
//
////            for (int i = 0; i < answer.length; i++) {
////                System.out.print(answer[i] + " ");
////            }
////            System.out.println();
//
//            if (answer[0] == answer[1] || answer[1] == answer[2]
//                    || answer[2] == answer[0]) {
//                eq = true;
//            }
//        } while (eq);
//
//        // 2. ------------------------
//        Scanner sc = new Scanner(System.in);
//        int[] input = new int[3];
//        while (true) {
//            System.out.print("Input number...");
//            for (int i = 0; i < input.length; i++) {
//                input[i] = sc.nextInt();
//            }
//
//            // Strike / Ball check
//            int strike = 0;
//            int ball = 0;
//            for (int i = 0; i < answer.length; i++) {
//                for (int j = 0; j < answer.length; j++) {
////                    System.out.println(i + " " + j);
//                    if (answer[i] == input[j]) {
//                        if (i == j) {
//                            strike++;
//                        } else {
//                            ball++;
//                        }
//                    }
//                }
//            }
//
//            // print strike/ball
//            System.out.println(" strike : " + strike + ", ball : " + ball);
//
//            // exit condition
//            if (strike == 3) {
//                System.out.println("Good Game!");
//                break;
//            }
//        }
//    }
//}
