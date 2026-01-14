package pkg9.metotlar;

import java.util.Random;
import java.util.Scanner;

public class patikaOrnek3 {
    public static void main(String[] args) {
     //sayı tahmin oyunu
     int tahmin,can=5;
        Random rand=new Random();
        Scanner scan =new Scanner(System.in);
        int sayi=rand.nextInt(100);
        boolean oyunDurum=false;
        System.out.println(sayi);
        System.out.println("Sayı Tahmin oyunu");
        System.out.println("0-99 arasında sayı tuttum");
        while (can>0) {            
            System.out.println("Tahminiz: ");
            tahmin=scan.nextInt();
            if (tahmin<0 || tahmin>99) {
                System.out.println("Lütfen 0-99 arası bir sayı giriniz");
                continue;
            }
            if (tahmin==sayi) {
                oyunDurum=true;
                break;
            }
            else
                System.out.println("Yanlis,tekrar deneyiniz! Kalan can: "+ --can);
            
            if (oyunDurum) {
                System.out.println("Tebrikler Doğru Tahmin");
                System.out.println("Sayınız:"+sayi);
                System.out.println("Kalan Can:"+can);
            }
            else
                System.out.println("Basaramadiniz!");
        }
    }
    
}
