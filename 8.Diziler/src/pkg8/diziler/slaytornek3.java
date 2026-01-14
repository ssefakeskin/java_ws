package pkg8.diziler;

import java.util.Arrays;
import java.util.Scanner;

public class slaytornek3 {
    public static void main(String[] args) {
        Scanner k =new Scanner(System.in);
int matris1[][]=new int[3][4];
        System.out.println("Matris degerlerini gir:");
        for (int i = 0; i < matris1.length; i++) {
            for (int j = 0; j < matris1[i].length; j++) {
                matris1[i][j]=k.nextInt();
            }
        }
        for (int i = 0; i < matris1[i].length; i++) {
            Arrays.sort(matris1[i]);//küçükten büyüğe sıralar
        }
        
        for (int i = 0; i < matris1.length; i++) {
            for (int j = 0; j < matris1[i].length; j++) {
                System.out.print(matris1[i][j]+" ");
            }
            System.out.println();
        }
        
    }
    
}
