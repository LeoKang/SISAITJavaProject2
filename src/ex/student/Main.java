package ex.student;

import java.util.Scanner;

//2026-12-08
//학생(Student) 클래스 :(학번, 성명)
// -> 3명 생성하고,
// 해당 내용을 콘솔에 출력
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] stu = new Student[3];
        for (int i = 0; i < stu.length; i++) {
            int number = sc.nextInt();
            String name = sc.next();

//            System.out.println(number + " " + name);

            stu[i] = new Student(number, name);
        }

        for (int i = 0; i < stu.length; i++) {
            stu[i].print();
        }
    }
}
