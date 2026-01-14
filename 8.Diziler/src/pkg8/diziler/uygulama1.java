package pkg8.diziler;

import java.util.Scanner;

public class uygulama1 {
    public static void main(String[] args) {
    //dizinin elmanlarını kullanıcıdan al
    //daha sonra dizinin içindeki elemanların asal olanlarını ayrı bir şekilde yazdır

        System.out.println("ASAL SAYI BULMA UYGULAMASINA HOŞGELDİNİZ");
        System.out.println("*************************************************");
        
        int asalToplam=0;
        int asalOlmayanToplam=0;
        
        String asalSayilar="";
        String asalOlmayanSayilar="";
        
        boolean asalMi=false;
        
        Scanner k =new Scanner(System.in);
        System.out.println("Dizinin Elaman Sayisini Giriniz: ");
        int diziuzunluk=k.nextInt();
        k.nextLine();
        int[] sayilar=new int[diziuzunluk];
        for (int i = 0; i < sayilar.length; i++) {
            System.out.println("Dizinin "+i+". index degerinin girin");
            sayilar[i]=k.nextInt();
            k.nextLine();
        }
        for(int sayi:sayilar){
            for (int j = 2; j < sayi; j++) {
                if (sayi%j==0) {
                    asalOlmayanToplam++;
                    asalOlmayanSayilar+=String.valueOf(sayi)+" ";
                    break;
                }
                else{
                 asalMi=true;   
                    
                }
            }
            if (asalMi) {
                asalToplam++;
                asalSayilar+=String.valueOf(sayi)+" ";
                asalMi=false;
            }
        }
        System.out.println("ASAL BILGILERI");
        System.out.println("Asal Toplam: "+asalToplam+" Asal Sayilar= "+asalSayilar);
        System.out.println("-----------------------------------------------------------------");
        
        System.out.println("ASAL OLMAYAN BILGILERI");
        System.out.println("Asal Olmayan Toplam: "+asalOlmayanToplam+" Asal Olmayan Sayilar= "+asalOlmayanSayilar);
        System.out.println("-----------------------------------------------------------------");
        
    }
    
}
