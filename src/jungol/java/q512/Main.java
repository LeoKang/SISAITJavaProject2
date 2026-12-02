package jungol.java.q512;

//public class Main {
//    public static void main(String[] args) {
//        int a = 49;
//        double b = 0.2683;
//
//        System.out.println("%d * %.6f= %6f%", a, b , a * b);
//    }
//}

public class Main {
    public static void main(String[] args) {
        int weight = 49;
        double ratio = 0.2683;

        System.out.printf("%d * %f = %f\n", weight, ratio, weight * ratio);
        System.out.print(weight + " * "
                + String.format("%f", ratio)
                + " = " + (weight * ratio));
    }
}
