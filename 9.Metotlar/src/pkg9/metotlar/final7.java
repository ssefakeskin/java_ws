package pkg9.metotlar;

import java.util.Scanner;

public class final7 {
    public static void main(String[] args) {
    //soru4:Klavyeden girilen sayılar içerisinde sıfır sayısı girildiğnde o ana kadar girilen
    //sayıları toplayan sonucu ekrana yazan ve bu işlemi 10 kez tekrarlayan programı yazınız.
    Scanner k =new Scanner(System.in);
        for (int i = 0; i < 10; i++) {
            int toplam=0;
        while (true) {          
            System.out.println("Lutfen sayı giriniz: ");
            int girilenSayı=k.nextInt();
            if (girilenSayı==0) {
                break;
            }
            else
                toplam+=girilenSayı;
        }
            System.out.println("TOPLAM:"+toplam);
        }
    }
    
}
