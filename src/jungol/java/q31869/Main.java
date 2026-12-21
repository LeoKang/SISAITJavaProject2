package jungol.java.q31869;

public class Main {
    public static void main(String[] args) {
        int[][] a = new int[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (i == 0 || j == 0) {
                    a[i][j] = 1;
                } else {
                    a[i][j] = a[i][j - 1] + a[i - 1][j];
                }
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}

//public class Main {
//    public static void main(String[] args) {
//        int[][] ar = new int[5][5];
//
//        // 1행 '1'로 초기화
//        for (int i = 0; i < ar.length; i++) {
//            ar[0][i] = 1;
//        }
//        // 1열 '1'로 초기화
//        for (int i = 0; i < ar.length; i++) {
//            ar[i][0] = 1;
//        }
//
//        // 나머지 일반항 채우기
//        for (int i = 1; i < ar.length; i++) {
//            for (int j = 1; j < ar[i].length; j++) {
//                ar[i][j] = ar[i - 1][j] + ar[i][j - 1];
//            }
//        }
//
/// /        System.out.println("--------------");
//        for (int i = 0; i < ar.length; i++) {
//            for (int j = 0; j < ar[i].length; j++) {
//                System.out.print(ar[i][j] + " ");
//            }
//            System.out.println();
//        }
//    }
//}
