package jungol.java.q613;

// 1. 사용자 입력 처리(Scanner)
// 2. Student 멤버변수, 메서드(get/set) 구현
// 3. Student instance 생성
// 4. set
// 5. print

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        String school = sc.next();
        int grade = sc.nextInt();
//        System.out.println(name);
//        System.out.println(school);
//        System.out.println(grade);

        Student stu1 = new Student();
        stu1.setName(name);
        System.out.println("Name : " + stu1.getName());
        stu1.setSchool(school);
        System.out.println("School : " + stu1.getSchool());
        stu1.setGrade(grade);
        System.out.println("Grade : " + stu1.getGrade());
    }
}

class Student {
    private String name;
    private String school;
    private int grade;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }
}