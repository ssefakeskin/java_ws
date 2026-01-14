package pkg9.metotlar;

import java.util.Scanner;

public class Metotlar {
   static String adSoyad;
   static int yas; //global değişken 

    public static void main(String[] args) {
        Scanner klavye =new Scanner(System.in);
        System.out.println("Sayiyi girin");
        int sayi=klavye.nextInt();
        int sonuc=faktoriyel(sayi);
         //Metotlar nesne = new Metotlar();
        //int sonuc= nesne.faktoriyel(sayi);//static yazılmasaydı 
      System.out.println(sonuc);
      
    }
    void metot1(int sayi){
        
    }
    
   /* private metot2(int sayi1,int sayi2){//metot denemez.hatalı metod geri dönüşü yok
        
    }
*/
    private int metot2(int sayi1,int sayi2){//private olduğu için başka bir sınıfa erişilemez
        int sonuc=sayi1+sayi2;
        return sonuc;
    }
   public static int faktoriyel(int sayi){//static ile ramde yer tutar,static yazmadan nesne olarak çağırman gerekir
       /*
       public yazmadan java otomatik -->friendly alur
       protected
       private
       public
       */
       
       int sonuc=1;
       for (int i = 1; i <= sayi; i++) {
           sonuc*=i;
       }
       return sonuc;
   }
    public void ogrenciGetir(int ogrNo){
        String adSoyad="Ahmet Ak";
        int yas=20;
    }
    /*  
        System.out.println("Metotdan Once");
        System.out.println(adSoyad);--->null
        System.out.println(yas);--->0
        ogrenciGetir(1);
        System.out.println("Metotdan Sonra");
        System.out.println(adSoyad);--->Ahmet ak 
        System.out.println(yas);--->20
        */
    int[] dizi={5,6,1,5,3,698,85,7};
    Metotlar nesne=new Metotlar();
    int max=enBuyukBul(dizi);
    
  public static int enBuyukBul(int[] dizi){
        int max=dizi[0];
        for (int i = 1; i < dizi.length; i++) {
            if (dizi[i]>max) {
                max=dizi[i];
            }
            return  max;
        }
    
            
    

