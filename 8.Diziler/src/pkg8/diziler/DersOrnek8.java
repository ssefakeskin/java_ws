package pkg8.diziler;

import java.util.Scanner;

public class DersOrnek8 {
     public static void main(String[] args) {
        int[] dizi = {1, 2, 3, 4, 5};
        int[][] matris = new int[dizi.length][dizi.length];

        for (int i = dizi.length - 1; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                matris[dizi.length - i - 1][j] = dizi[j];
            }
        }

        for (int i = 0; i < dizi.length; i++) {
            for (int j = 0; j < dizi.length; j++) {
                if (matris[i][j] != 0) {
                    System.out.print(matris[i][j] + " ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
     }
}


