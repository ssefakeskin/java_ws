package dersornekleri;

import java.util.Scanner;

public class DersOrnekleri11 {
    public static void main(String[] args) {
        Scanner k=new Scanner(System.in);
        System.out.println("n sayisini gir: ");
        int n =k.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i==j || (i+j)==n-1) {
                     System.out.print("*");
                }
                else
                    System.out.print(" ");
            }
             System.out.println("");
        }
    }
    
}
