package jungol.java.q31793;

import java.util.Scanner;

class ScorePair {
    private int first;
    private int second;

    public ScorePair(int first, int second) {
        this.first = first;
        this.second = second;
    }

    // 두 점수의 합계를 반환하는 메서드 getTotal()를 작성하시오.
    public int getTotal() {
        return first + second;
    }

    // 두 점수의 실수 평균을 반환하는 메서드 getAverage()를 작성하시오.
    public double getAverage() {
        return getTotal() / (double)2;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int test = 0; test < t; test++) {
            int first = sc.nextInt();
            int second = sc.nextInt();
            ScorePair scores = new ScorePair(first, second);
            System.out.println(scores.getTotal() + " " + scores.getAverage());
        }
        sc.close();
    }
}
