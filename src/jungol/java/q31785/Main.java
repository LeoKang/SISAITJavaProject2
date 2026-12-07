package jungol.java.q31785;

import java.util.Scanner;

class Book {
    private String title;
    private int pages;

    public Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public int getPages() {
        return pages;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int test = 0; test < t; test++) {
            String title = sc.next();
            int pages = sc.nextInt();
            // Book 객체를 만들고 제목과 쪽수를 출력하시오.
//            System.out.println(title + " " + pages);
            Book book = new Book(title, pages);
            System.out.println(book.getTitle() + " " + book.getPages());
        }
    }
}
