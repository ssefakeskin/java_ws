package enesbayramornekler;
import java.util.Scanner;
public class Ornek1 {
    public static void main(String[] args) {
        
   //vize1%30 --- vize2%30 --- final%40
   //GEÇME NOTU 60
   
   Scanner scanner =new Scanner(System.in);
   
        System.out.print("adınızı giriniz:");
      String isim = scanner.nextLine();
        System.out.print("soyadınızı giriniz:");
        String soyisim = scanner.nextLine();
        System.out.print("dersi giriniz:");
      String dersismi = scanner.nextLine();
        System.out.print("vize1 notunu giriniz:");
      double vize1=scanner.nextDouble();
        System.out.println("vize2 notunuzu giriniz");
      double vize2=scanner.nextDouble();
        System.out.println("final notunuzu giriniz");
      double finalnot=scanner.nextDouble();
      double sonuc= (vize1*0.3) + (vize2*0.3) + (finalnot*0.4);
              if(sonuc>=60)
              {
                  System.out.println(isim+" "+soyisim+"adlı öğrenci "+dersismi+"dersinden" + sonuc+ "ortalamayla geçmiştir.");
                  
              }
        
              else{ 
                  System.out.println("Dersten kaldınız:/");
              }     
        
        
    }
    
}
