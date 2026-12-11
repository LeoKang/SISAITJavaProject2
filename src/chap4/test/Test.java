package chap4.test;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Test {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        try {
            String line = br.readLine();
            int n = Integer.parseInt(line);
            System.out.println(n);
        } catch (Exception e) {

        }
    }
}
