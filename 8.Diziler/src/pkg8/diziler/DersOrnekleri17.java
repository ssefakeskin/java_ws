package pkg8.diziler;

import java.util.Scanner;

public class DersOrnekleri17 {
    public static void main(String[] args) {
     //Kullanıcıdan dizi eleman sayısnıalıp bu boyuttadizi oluşturan ;dizi elemanlarını yine kullanıcıdan alan program
      Scanner k=new Scanner(System.in);
        System.out.println("Dizininz kaç elamanlı olsun");
        int diziuzunluk=k.nextInt();
        k.nextLine();//int den sonra entere karakter olarak algılar nextLine a atar enterı yakalayıp boşa çıkartmak gerek
        String[] isimler=new String[diziuzunluk];
        for (int i = 0; i <diziuzunluk; i++) {
            System.out.println("Dizinin "+(i)+". index degerini giriniz");
            isimler[i]=k.nextLine();
            
        }
        for (int i = 0; i <isimler.length; i++) {
            System.out.println(isimler[i]);
        }
        
        
        
        
        
        
    }
    
}
