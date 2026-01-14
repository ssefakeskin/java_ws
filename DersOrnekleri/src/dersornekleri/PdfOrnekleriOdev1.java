package dersornekleri;

import java.util.Scanner;

public class PdfOrnekleriOdev1 {
    public static void main(String[] args) {
          Scanner k=new Scanner(System.in);
//     1-)
//        System.out.print("Birinci Sayiyi Giriniz: ");
//        double sayi1 =k.nextDouble();
//        System.out.print("Ikinci Sayiyi Giriniz: ");
//        double sayi2 =k.nextDouble();
//        System.out.print("Ucuncu Sayiyi Giriniz: ");
//        double sayi3 =k.nextDouble();
//        sayi1=1/sayi1;
//        sayi2=1/sayi2;
//        sayi3=1/sayi3;
//        double toplam =sayi1+sayi2+sayi3; //Math.pow((1/sayi1+1/sayi2+1/sayi3),-1)---> kuvvet alır
//        System.out.println("Sonuc: "+1/toplam);
        


//     2-)
//        System.out.print("Celsiusa Cevirmek Istediginiz Fahrenhayt Derecesini Giriniz: ");
//        double F=k.nextDouble();
//        double C=(F-32)*5/9;
//        System.out.println("C= " +C);
        
        
        System.out.print("Lutfen 1.Sayiyi Giriniz= ");    
        int sayi1=k.nextInt();
        System.out.print("Lutfen 2.Sayiyi Giriniz= ");    
        int sayi2=k.nextInt();
        System.out.print("Lutfen 3.Sayiyi Giriniz= ");    
        int sayi3=k.nextInt();
        int temp;
        temp=sayi1;
        sayi1=sayi3;
        sayi3=temp;
        System.out.println("1.Sayi= "+sayi1);
         System.out.println("2.Sayi= "+sayi2);
          System.out.println("3.Sayi= "+sayi3);
        
        
        
        
        
    }
}
