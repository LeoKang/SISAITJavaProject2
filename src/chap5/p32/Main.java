package chap5.p32;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> list1 = new ArrayList<String>();
        List<String> list2 = new LinkedList<String>();

        long timeStart, timeEnd;

        timeStart = System.nanoTime();
        for (int i = 0; i < 10000; i++) {
            list1.add(0, String.valueOf(i));
        }
        timeEnd = System.nanoTime();
//        System.out.println("ArrayList  걸린시간 : " + (timeEnd - timeStart) + "ns");
        System.out.printf("ArrayList  걸린시간 : %8d ns\n", (timeEnd - timeStart));

        timeStart = System.nanoTime();
        for (int i = 0; i < 10000; i++) {
            list2.add(0, String.valueOf(i));
        }
        timeEnd = System.nanoTime();
//        System.out.println("LinkedList 걸린시간 : " + (timeEnd - timeStart) + "ns");
        System.out.printf("LinkedList 걸린시간 : %8d ns\n", (timeEnd - timeStart));
    }
}
