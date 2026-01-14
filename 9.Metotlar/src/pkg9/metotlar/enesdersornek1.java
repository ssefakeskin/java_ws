package pkg9.metotlar;

import java.util.Scanner;

public class enesdersornek1 {
    public static void main(String[] args) {
        //girilen sayının tek mi çift mi olduğunu bulalım ve ekrana yazdıralım
        //koşul,döngü,dizi,method,scanner kullanarak 
        System.out.println("SAYININ TEK MI CIFT MI OLDUGUNU BULMA PROGRAMI");
        Scanner scanner=new Scanner(System.in);
        System.out.println("Dizinin Elaman Sayısını Giriniz: ");
        int diziLength=scanner.nextInt();
        
        int[] sayilar=new int[diziLength];
        
        for (int i = 0; i < sayilar.length; i++) {
            System.out.println("Dizinin"+i+".index degerinş giriniz: ");   
            sayilar[i]=scanner.nextInt();
            scanner.nextLine();//enterı boşa çıkarmak için
        }//artık dizinin içi dolu
        for (int deger : sayilar) {
            tekMiCiftMi(deger);
            //metot:bir kere yaz istediğin yerde istediğin kadar kullan...
        }
    }
    public static void tekMiCiftMi(int sayi){
        if (sayi%2==0) {
            System.out.println("Sayi: "+sayi+" cifttir");
        }
        else
            System.out.println("Sayi:"+sayi+" tektir");
    }
    
    
    
    
    
    
}
