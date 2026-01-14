package dersornekleri;

import java.util.Scanner;

public class PdfOrnekleriOdev2 {
    public static void main(String[] args) {
        Scanner k =new Scanner(System.in);
        
//       1-)
//
//        System.out.print("Lutfen bir x degeri giriniz: ");
//        double x =k.nextDouble();
//        double Ffonksiyon;
//        double Gfonksiyon;
//        if (x>0) {
//            Ffonksiyon=1/(1+x);
//            Gfonksiyon=1/(x+x*x);
//        }
//        else{
//            Ffonksiyon=1/(1+x*x);
//            Gfonksiyon=1/(1+x+x*x+x*x*x);//Math.pow(x,3)--->x in küpünü alır
//        }        
//        System.out.println("F fonksiyonunun degeri: "+Ffonksiyon);
//        System.out.println("G fonksiyonun degeri: "+Gfonksiyon);

//        2-)
        
//        System.out.print("Lutfen bir x degeri giriniz: ");
//        double x =k.nextDouble();
//        double Ffonksiyon;
//        double a=(x-10);
//        if (x<100) {
//            if (10<=x) {
//                Ffonksiyon=x*x*3/2;
//                     
//            }
//            else if (x>0) {
//                Ffonksiyon=x;
//            }
//            else
//                Ffonksiyon=-1*x;
//        }
//        else
//            
//         Ffonksiyon=a*a;
//        Ffonksiyon/=100;
//        
//        System.out.println("Fonksiyonunuzun Degeri: "+Ffonksiyon);

//        3-)         
//
//        System.out.print("Karekokunu Hesaplamak Istediginiz Bir Sayi Giriniz: ");
//        double sayi =k.nextDouble();
//        double sonuc;
//        if (sayi>0) {
//            sonuc=Math.sqrt(sayi);
//            System.out.println("Girdiginiz Sayinin Karekoku: "+sonuc);
//        }
//        else{
//            System.out.print("Karekökün Içerisi Negatif Olamaz Lutfen Pozitif Bir Sayi Giriniz");
//            System.exit(1);
//        }
            
          

        System.out.print("Gunluk Sattiginiz Urun Miktarini Giriniz: ");
        int SatilanUrun =k.nextInt();
        int AlınacakPara;
        if (SatilanUrun<30) {
        AlınacakPara=300+SatilanUrun*50 ;
        System.out.println("Elamana Verilecek Para: "+AlınacakPara);
        }
        else {
        AlınacakPara=400+(SatilanUrun-30)*60+30*50;
        System.out.println("Elamana Verilecek Para: "+AlınacakPara);        }

//          5-)
//
//        System.out.print("Lutfen 1.Sayiyi Giriniz:");
//        int sayi1=k.nextInt();
//        System.out.print("Lutfen 2.Sayiyi Giriniz:");
//        int sayi2=k.nextInt();
//        System.out.print("Lutfen 3.Sayiyi Giriniz:");
//        int sayi3=k.nextInt();
//        int enkucuk;
//        if (sayi1>sayi2 && sayi1>sayi3) {
//            if (sayi2>sayi3) {
//                enkucuk=sayi3;
//                System.out.println("Girdiginiz Sayilardan En Kucugu: "+enkucuk);
//            }
//            else{
//                enkucuk=sayi2;
//                System.out.println("Girdiginiz Sayilardan En Kucugu: "+enkucuk);
//            }
//        }
//         if (sayi2>sayi1 && sayi2>sayi3) {
//            if (sayi1>sayi3) {
//                enkucuk=sayi3;
//                System.out.println("Girdiginiz Sayilardan En Kucugu: "+enkucuk);
//            }
//            else{
//                enkucuk=sayi1;
//                System.out.println("Girdiginiz Sayilardan En Kucugu: "+enkucuk);
//            }
//        }
//          if (sayi3>sayi1 && sayi3>sayi2) {
//            if (sayi2>sayi1) {
//                enkucuk=sayi1;
//                System.out.println("Girdiginiz Sayilardan En Kucugu: "+enkucuk);
//            }
//            else{
//                enkucuk=sayi2;
//                System.out.println("Girdiginiz Sayilardan En Kucugu: "+enkucuk);
//            }
//        }

//        6-)
//
//        System.out.print("Lutfen 1.Sayiyi Giriniz: ");
//        double sayi1=k.nextDouble();
//        System.out.print("Bir İşlem Sembolü Giriniz(+,-,*,/): ");
//        char operator=k.next().charAt(0);
//        System.out.print("Lutfen 2.Sayiyi Giriniz: ");
//        double sayi2=k.nextDouble();
//        double sonuc;
//
//        if (operator=='+') {
//            sonuc =sayi1+sayi2;
//            System.out.println("Islem Sonucunuz: "+sonuc);
//                
//            }
//        if (operator=='-') {
//           sonuc= sayi1-sayi2;
//           System.out.println("Islem Sonucunuz: "+sonuc);
//        }
//        if (operator=='*') {
//            sonuc =sayi1*sayi2;
//            System.out.println("Islem Sonucunuz: "+sonuc);
//        }
//        if (operator=='/') {
//            if (sayi2==0) {
//                System.out.println("Lutfen Sifirdan Farklı Bir Sayi Giriniz");
//                
//            }
//            else{
//               sonuc= sayi1/sayi2;
//                System.out.println("Islem Sonucunuz: "+sonuc);
      //char'ı kontrol etmek içinek tek tırnak kullanılır
//            }
//        }
//            








    }
}
