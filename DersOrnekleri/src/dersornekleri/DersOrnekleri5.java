package dersornekleri;

import java.util.Scanner;

public class DersOrnekleri5 {
    public static void main(String[] args) {
        Scanner k=new Scanner(System.in);
        System.out.println("X degerini giriniz.");
        int x=k.nextInt();
        int a=0;
        for (int i = 0; i < x; i++) {
           int zar1=(int)(Math.random()*6)+1;
           int zar2=(int)(Math.random()*6)+1;
            if (zar1+zar2>a) {
                a=zar1+zar2;
            }
        }
        System.out.println("Zarlar Toplamı: "+a);
        
    }
    
}
