package jungol.java.q25483;

public class Main {
    public static void main(String[] args) {
        char[] arr = new char[26];
        char alpha = 'A';
        for (int i = 25; i >= 0; i--) {
            arr[i] = alpha++;
        }

        for (int i = 0; i < 26; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
