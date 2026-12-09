package jungol.java.q31787;

import java.util.Scanner;

class Player {
    private String name;
    private int level;
    private int health;

    public Player(String name, int level, int health) {
        // 전달받은 이름, 레벨, 체력을 인스턴스 변수에 저장하시오.
        this.name = name;
        this.level = level;
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getHealth() {
        return health;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Player[] parr;
        int t = sc.nextInt();
        parr = new Player[t];

        for (int test = 0; test < t; test++) {
            String name = sc.next();
            int level = sc.nextInt();
            int health = sc.nextInt();

            Player player = new Player(name, level, health);
            parr[test] = player;
//            System.out.println(player.getName() + " " + player.getLevel() + " " + player.getHealth());
        }

        for (int test = 0; test < t; test++) {
            System.out.println(parr[test].getName() + " " + parr[test].getLevel() + " " + parr[test].getHealth());
        }
    }
}
