package pkg8.diziler;

import java.util.ArrayList;
import java.util.Scanner;

public class ferhatOrnek1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sayi;
        boolean durum=true;
        System.out.println("Listede aranacak sayı: ");
        sayi=sc.nextInt();
        
        ArrayList<Integer> sayiListesi=new ArrayList<>();
        sayiListesi.add(121);
        sayiListesi.add(32);
        sayiListesi.add(2423);
        sayiListesi.add(16);
        
        for (int i = 0; i < sayiListesi.size(); i++) {
            if (sayiListesi.get(i)==sayi) {
                System.out.println("Sayı bulundu");
                System.out.println("İndexi"+i);
                durum=false;
            }
            
        }
        if (durum) {
            System.out.println("Sayi bulunamadı");
        }
        
        sc.close();
    }
           
    
}
