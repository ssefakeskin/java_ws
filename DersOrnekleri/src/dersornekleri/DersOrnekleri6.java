package dersornekleri;

import java.util.*;

public class DersOrnekleri6 {
    public static void main(String[] args) {
        Scanner k =new Scanner(System.in);
        System.out.print("Kelimeyi giriniz:");
        String a=k.next();
        int uzunluk=a.length();
         boolean c;
         int kucuk=0;
         int buyuk=0;
        for (int i = 0; i<uzunluk ; i++) {
           char b =a.charAt(i);
          c=Character.isLowerCase(b);
            if (c==true) {
                kucuk+=1;
            }
            else
                buyuk+=1;
            }
        System.out.println("Kucuk harf sayısı:"+kucuk);
        System.out.println("Buyuk harf sayısı:"+buyuk);
       }
        
        
    }
    
