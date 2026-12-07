package jungol.java.q31784;

import java.util.Scanner;

class Student {
    private String name;
    private int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int test = 0; test < t; test++) {
            String name = sc.next();
            int score = sc.nextInt();
            Student student = new Student(name, score);
            System.out.println(student.getName() + " " + student.getScore());
        }
    }
}
