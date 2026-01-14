package pkg9.metotlar;

import java.util.Scanner;

public class final1 {
    public static void main(String[] args) {
        Scanner k=new Scanner(System.in);
        System.out.println("Ogrenci sayisini giriniz(5'ten fazla olmalı)");
        int ogrSayi=k.nextInt();
        int maxNot=0;
        int indis=0;
        String[] isimDizi=new String[ogrSayi];
        int[] notDizi=new int[ogrSayi];
        for (int i = 0; i < ogrSayi; i++) {
            System.out.print((i+1)+".Ogrencinin adı:");
            isimDizi[i]=k.nextLine();
            System.out.println((i+1)+".Ogrencini notu");
            notDizi[i]=k.nextInt();
        }
        for (int i = 0; i < ogrSayi; i++) {
            if (notDizi[i]>maxNot) {
             maxNot=notDizi[i];
             indis=i;
            }
            
        }
        System.out.print("En yüksek not alan ogrenci:"+isimDizi[indis]);
        System.out.print("En yüksek not alan ogrencinin notu:"+maxNot);
    }
    
}
