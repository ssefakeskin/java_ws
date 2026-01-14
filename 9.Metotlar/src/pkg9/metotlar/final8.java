package pkg9.metotlar;

import java.util.Scanner;

public class final8 {
    public static void main(String[] args) {
    //soru5:Klayveden rastgele sayılar giriliyor. Bu sayılar içinde 10 tane asal sayı
    // girildiğnde bu sayıları diziye atan ve dizidekş en büyük sayıyı ekrana yazan programı yazınız.
    //NOT: Main programı yazılması yeterlidir!
    int[] girilenAsalSayılar=new int[10];
    int sayac=0;
        Scanner k=new Scanner(System.in);
        while (sayac<=10) { 
            boolean asalMi=false;
            System.out.print("Lütfen sayı giriniz:");
            int girilenSayi=k.nextInt();
            for (int i = 2; i < girilenSayi; i++) {
                if (girilenSayi%i==0) {
                    asalMi=false;
                    break;
                }
                else
                    asalMi=true;
            }
            if (asalMi) {
                sayac++;
            }
        }
    
    
    }
    
}
