package jungol.java.q31791;

import java.util.Scanner;

class ScoreRecord {
    private String name;
    private int score;

    public ScoreRecord(String name, int initialScore) {
        this.name = name;
        score = initialScore;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        // 점수를 전달받은 값으로 바꾸시오.
        this.score = score;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int test = 0; test < t; test++) {
            String name = sc.next();
            int initialScore = sc.nextInt();
            int firstScore = sc.nextInt();
            int secondScore = sc.nextInt();
            ScoreRecord record = new ScoreRecord(name, initialScore);
            record.setScore(firstScore);
            int first = record.getScore();
            record.setScore(secondScore);
            System.out.println(record.getName() + " " + first + " " + record.getScore());
        }
    }
}
