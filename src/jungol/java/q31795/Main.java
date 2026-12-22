package jungol.java.q31795;

import java.util.Scanner;

class TicketStock {
    private int remaining;

    public TicketStock(int stock) {
        remaining = stock;
    }

    public boolean reserve(int quantity) {
        // 예약 성공 여부에 맞게 남은 표 수를 처리하시오.
        if (remaining >= quantity) {
            remaining -= quantity;
            return true;
        } else
            return false;
    }

    public int getRemaining() {
        return remaining;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int test = 0; test < t; test++) {
            int stock = sc.nextInt();
            int firstQuantity = sc.nextInt();
            int secondQuantity = sc.nextInt();
            TicketStock tickets = new TicketStock(stock);
            boolean firstResult = tickets.reserve(firstQuantity);
            boolean secondResult = tickets.reserve(secondQuantity);
            System.out.println(firstResult + " " + secondResult + " " + tickets.getRemaining());
        }
        sc.close();
    }
}
