package jungol.java.q29484;

public class Main {
    public static void main(String[] args) {
        String str = "Hello, world!";
        String a = str.substring(0, 1);
        String b = str.substring(4, 5);
        int len = str.length();
        String c = str.substring(len - 1, len);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        char d = str.charAt(len - 1);
        System.out.println(d);
    }
}
