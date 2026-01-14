package dersornekleri;

import java.util.Scanner;

public class Odev2 {
    public static void main(String[] args) {
        Scanner k =new Scanner(System.in);
       /*
        1-)
        System.out.print("Lutfen dogum yilinizi giriniz: ");
        int DogumYili = k.nextInt();
        int SuankiYil = 2023;
        if (SuankiYil-DogumYili>=18) {
            System.out.println("Resit");
        }
        else
            System.out.println("Resit Degil");
        
        */
       /*
       2-)
       System.out.println("Lutfen aldiginiz notu giriniz: ");
        int not =k.nextInt();
        if (100>=not && not>=90) {
            System.out.println("AA");
        }
        else if (90>not && not>=80) {
            System.out.println("BA");
            
        }
        else if (80>not && not>=75) {
            System.out.println("BB");            
        }
        else if (75>not && not>=70) {
            System.out.println("BC");
        }
        else if (70>not && not>=60) {
            System.out.println("CC");
        }
        else if (60>not && not>=50) {
            System.out.println("DC");
        }
        else if (50>not) {
            System.out.println("FF");
            
        }
        */
       /*
       
       3-)
        System.out.print("Vize notunuzu giriniz: ");
        int VizeNot=k.nextInt();
        System.out.print("Final notunuzu giriniz: ");
        int FinalNot=k.nextInt();
        double YSS =(0.4*VizeNot)+(0.6*FinalNot);
        System.out.print("Kac saat devamsizlik yaptiginizi giriniz: ");
        int Devamsizlik =k.nextInt();
        if (YSS>=50 && Devamsizlik<=4 && FinalNot>=50) {
            System.out.println("GECTINIZ");
            
        }
        else
            System.out.println("KALDINIZ");
        
        
        */
       
        /*
       4-)
       System.out.print("Urunun Giris Fiyatini Giriniz: ");
        int Giris =k.nextInt();
       double IndirimMiktari=(Giris*0.1)+(Giris*0.9)*0.1;
       double SonFiyat =(Giris*0.9)*0.9;
        if (IndirimMiktari>=20) {
            System.out.println("Indiriminiz 20TL den fazladir");
            System.out.println("Urunun Etiket Fiyati: "+ Giris ); 
            System.out.println("Indirim Miktari: " + IndirimMiktari);
            System.out.println("Odenecek Tutar: "+ SonFiyat);
        }
        else{
             System.out.println("Indiriminiz 20TL den azdir");
             System.out.println("Urunun Etiket Fiyati: "+ Giris ); 
             System.out.println("Indirim Miktari: " + IndirimMiktari);
             System.out.println("Odenecek Tutar: "+ SonFiyat);
        }
       */
        /*
       5-)
        System.out.print("Sepetinizin ne kadar oldugunu yaziniz: ");
        int Sepet=k.nextInt();
        int kargo =30;
        if (Sepet>=250) {
            System.out.println("Odemezniz gereken tutar: "+Sepet*0.9);
        }
        else if (Sepet>=150) {
            System.out.println("Odemezniz gereken tutar: "+Sepet);
            
        }
        else if (150>Sepet) {
            Sepet+=kargo;
            System.out.println("Odemezniz gereken tutar: "+Sepet);
            
        }
       */
        int AcilisUcreti=20;
        double OdenilecekTutar =0;
        System.out.print("Oynanilan dakikayi giriniz: ");
        double  OynanilanDakika=k.nextDouble();
        if (OynanilanDakika<=30) {
            System.out.println("Odemeniz Gereken Tutar: "+AcilisUcreti);
            
        }
        else if (OynanilanDakika<=60 && OynanilanDakika%5==0) {
            OdenilecekTutar=((OynanilanDakika-30)/5*2)+AcilisUcreti;
            System.out.println("Odemeniz gereken tutar: "+OdenilecekTutar);
        }
        else if (OynanilanDakika<=60 && OynanilanDakika%5!=0) {
            OdenilecekTutar=((OynanilanDakika-30)/5*2)+AcilisUcreti+2;
            System.out.println("Odemeniz gereken tutar: "+OdenilecekTutar);
        }
        
        else if (OynanilanDakika<=120 && OynanilanDakika%5==0) {
            OdenilecekTutar=(OynanilanDakika-60)/5 + ((60-30)/5)*2+AcilisUcreti;
            System.out.println("Odemeniz gereken tutar: "+OdenilecekTutar);
        }
        else if (OynanilanDakika<=120 && OynanilanDakika%5!=0) {
            OdenilecekTutar=(OynanilanDakika-60)/5 + ((60-30)/5)*2 +1+AcilisUcreti;
            System.out.println("Odemeniz gereken tutar: "+OdenilecekTutar);
        }
        else if (OynanilanDakika>120 && OynanilanDakika%10==0) {
            OdenilecekTutar=(OynanilanDakika-120)/10 + (120-60)/5 + ((60-30)/5)*2+AcilisUcreti;
            System.out.println("Odemeniz gereken tutar: "+OdenilecekTutar);
        }
        else if (OynanilanDakika>120 && OynanilanDakika%10!=0) {
            OdenilecekTutar=(OynanilanDakika-120)/10 + (120-60)/5 + ((60-30)/5)*2+AcilisUcreti +1;
            System.out.println("Odemeniz gereken tutar: "+OdenilecekTutar);
        }
    }
}
