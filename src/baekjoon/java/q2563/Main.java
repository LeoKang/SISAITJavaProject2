package baekjoon.java.q2563;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean[][] map = new boolean[100][100];
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int px = sc.nextInt();
            int py = sc.nextInt();

            for (int y = py; y < py + 10; y++) {
                for (int x = px; x < px + 10; x++) {
                    map[y][x] = true;
                }
            }
        }

        int cnt = 0;
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (map[i][j])
                    cnt++;
            }
        }
        System.out.println(cnt);
    }
}
