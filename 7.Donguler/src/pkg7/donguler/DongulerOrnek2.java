package pkg7.donguler;

import java.util.Scanner;

public class DongulerOrnek2 {
    public static void main(String[] args) {
        
        //ASAL SAYI BULMA UYGULAMASI
        //1 ve kendisinden başka hiçbir sayıya bölünmeyen sayılar
        
        //2-3-4-5-6 ----> 7
        Scanner k =new Scanner(System.in);
        System.out.print("Bir Sayi Giriniz= ");
        int sayi =k.nextInt();
        boolean asalMi=false;
        
        for(int i=2;i<sayi;i++){
            if (sayi%i==0) {
                asalMi=false;
                break;
            }
            else
                asalMi=true;
        }
        if ( asalMi==true) {
            System.out.println("Asaldir");
        }
        else
            System.out.println("Asal Degildir");
        
    }
    
    
}
