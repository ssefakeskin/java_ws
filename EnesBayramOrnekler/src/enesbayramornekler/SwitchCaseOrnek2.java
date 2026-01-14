 package enesbayramornekler;

import java.util.Scanner;

public class SwitchCaseOrnek2 {
    public static void main(String[] args) {
    // Enes Bayram İBAN TR1234 000 567 985 345 6572 23 45  
    // Bilal Çamur İBAN TR1265 0780 127 985 345 7572 13 89
    /*
    bilalin kullanıcı adı ve şifresi bilal12 --- 123
    enesin kullanıcı adı ve şifrei--- enes55--- 456
    Bakiye görüntülemek için --->1
    Para çekmek için --->2
    Farklı hesaba para yatırmak için --->3
    Uygulamdan çıkmak için ---> q'tuşuna basınız
    */
    String islemsecenekleri= "Bakiye Görüntüleme--->1"//sona gel enter bas alta geçer
            + "Param Cekmek --->2"
            + "Farklı hesaba para yatırmak --->3"
            + "Cikis icin q tusuna basınız";
    Scanner scanner= new Scanner(System.in);
    double bilalbakiye=2450;
    double enesbakiye=1200;
    String bilalIBAN="TR1265 0780 127 985 345 7572 13 89";
    String enesIBAN="TR1234 000 567 985 345 6572 23 45";
    String bilalKullanici= "bilal12";
    String bilalSifre = "123";
    String enesKullanici= "enes55";
    String enesSifre = "456";
        System.out.println("ATM ye hosgeldiniz");
        System.out.println("Lütfen bilgierinizi giriniz");
        System.out.println("Kullanıcı Adı: ");
        String kullaniciadi =scanner.nextLine();
        System.out.println("Sifrenizi Giriniz: ");
        String sifre= scanner.nextLine();
        if (kullaniciadi.equals("bilal12") && sifre.equals("123")) {
            System.out.println("Bilal Camur hesabına giris yapildi");
            System.out.println(islemsecenekleri);
            System.out.println("Lütfen bir secim yapiniz");
            String secim=scanner.nextLine();
            switch (secim) {
                case "1":
                    System.out.println("Bakiyeniz: " + bilalbakiye);
                    break;
                case "2":
                    System.out.print("Cekmek istediginiz tutarı giriniz: ");
                    int cekilecektutar =scanner.nextInt();
                    if (bilalbakiye>=cekilecektutar) {
                        bilalbakiye-=cekilecektutar;
                        System.out.println("Para hesabınızdan cekildi");
                        System.out.println("Kalan bakiye" +bilalbakiye);
                    }
                    else
                        System.out.println("Bakiyenizden fazla para cekemezsiniz"); 
                    break;
                case "3":
                    System.out.println("Ne kadar yatırmak istiyorsunuz: ");
                    int yatirilacaktutar=scanner.nextInt();
                    if (yatirilacaktutar<=bilalbakiye) {
                        System.out.print("IBAN giriniz: ");
                        scanner.nextLine();//boşluğa kaçıyordu boşluğu kapattı
                        String yatirilacakIBAN =scanner.nextLine();
                        if (yatirilacakIBAN.equals(enesIBAN)) {//EQUALS EŞİTLİĞİ SORGULAR
                           
                            System.out.println("Para Enes Bayram adlı kişiye yatırılıyor...");
                            bilalbakiye-=yatirilacaktutar;
                            enesbakiye+=yatirilacaktutar;
                            System.out.println("Bakiyeniz: "+bilalbakiye);
                            
                        }
                        
                    }
                   break;
                   
                   
            }
        }
        else if (kullaniciadi.equals("enes55") && sifre.equals("456")) {
           
            System.out.println("Enes Bayram hesabına giris yapildi"); 
             System.out.println(islemsecenekleri);
        }
        else
            System.out.println("Kullanci adi ve sifreniz yanlis");
        
        
        
        
        
        
        
        
        
    }
    
}
