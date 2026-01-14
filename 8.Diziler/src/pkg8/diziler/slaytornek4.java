package pkg8.diziler;

import java.util.Scanner;

public class slaytornek4 {
    public static void main(String[] args) {
      // Matris boyutlarını belirle
        Scanner scanner=new Scanner(System.in);
        System.out.print("Matrisin satır sayısını giriniz: ");
        int satir = scanner.nextInt();
        System.out.print("Matrisin sütun sayısını giriniz: ");
        int sutun = scanner.nextInt();

        // Matris tanımlama
        int[][] matris = new int[satir][sutun];

        // Kullanıcıdan matris elemanlarını alma
        System.out.println("Matris elemanlarını giriniz:");
        for (int i = 0; i < satir; i++) {
            for (int j = 0; j < sutun; j++) {
                matris[i][j] = scanner.nextInt();
            }
        }

        // Satırların en küçük ve en büyük elemanlarını bul
        System.out.println("\nHer satırdaki en küçük ve en büyük elemanlar:");
        for (int i = 0; i < satir; i++) {
            int min = matris[i][0];
            int max = matris[i][0];
            for (int j = 1; j < sutun; j++) {
                if (matris[i][j] < min) min = matris[i][j];
                if (matris[i][j] > max) max = matris[i][j];
            }
            System.out.println("Satır " + (i + 1) + ": En küçük = " + min + ", En büyük = " + max);
        }

        // Sütunların en küçük ve en büyük elemanlarını bul
        System.out.println("\nHer sütundaki en küçük ve en büyük elemanlar:");
        for (int j = 0; j < sutun; j++) {
            int min = matris[0][j];
            int max = matris[0][j];
            for (int i = 1; i < satir; i++) {
                if (matris[i][j] < min) min = matris[i][j];
                if (matris[i][j] > max) max = matris[i][j];
            }
            System.out.println("Sütun " + (j + 1) + ": En küçük = " + min + ", En büyük = " + max);
        }

        // Tüm matrisin en küçük ve en büyük elemanlarını bul
        int genelMin = matris[0][0];
        int genelMax = matris[0][0];
        for (int i = 0; i < satir; i++) {
            for (int j = 0; j < sutun; j++) {
                if (matris[i][j] < genelMin) genelMin = matris[i][j];
                if (matris[i][j] > genelMax) genelMax = matris[i][j];
            }
        }
        System.out.println("\nMatrisin geneli:");
        System.out.println("En küçük eleman = " + genelMin);
        System.out.println("En büyük eleman = " + genelMax);

        scanner.close();  
        
        
        
        
    }
}
