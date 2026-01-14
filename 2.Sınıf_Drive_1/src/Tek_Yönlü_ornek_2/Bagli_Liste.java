package Tek_Yönlü_ornek_2;

import java.util.Scanner;

public class Bagli_Liste {
    public static void main(String[] args) {
        int secim;
        Scanner klavye=new Scanner(System.in);
        Liste ogrenciler=new Liste();
        
        do{
            System.out.println("1-Öğrenci basa ekle");
            System.out.println("2-ogrenci sona ekle");
            System.out.println("3-ogrenci araya ekle");
            System.out.println("4-ogrencileri listele");
            System.out.println("5-ogrenciyi bastan sil");
            System.out.println("6-sondaki ogrenciyi sil");
            System.out.println("7-numarası girilen ogrenciyi sil");
            System.out.println("8-numarası girilen ogrencinin bilgilerini gir");
            System.out.println("9-listedekiöğrenci sayısını getir");
            System.out.println("10-tek ve çift numaralı ogrencileri listele");
            System.out.println("11-ogrencilerin sınav ortalamalarını bul");
            System.out.println("12-genel sınav notu en düşük olan ogrenci getir");
            System.out.println("0-çıkış");
    secim=klavye.nextInt();
    
            switch (secim) {
                case 1:
                    System.out.println("Ogrencinin numarasını giriniz:");
                    int bno=klavye.nextInt();
                    System.out.println("Ogrencini adını giriniz:");
                    String bad=klavye.next();
                    System.out.println("Ogrenini soyadını giriniz:");
                    String bsoyad=klavye.next();
                    System.out.println("Ogrencinin vize notunu giriniz: ");
                    int bvize=klavye.nextInt();
                    System.out.println("Ogrencinin genel sınav notunu giriniz: ");
                    int bgenel=klavye.nextInt();
                    ogrenciler.basaEkle(bno, bad, bsoyad, bvize, bgenel);
                    break;
                    
                case 2:
                            System.out.println("Ogrencinin numarasını giriniz:");
                    int sno=klavye.nextInt();
                    System.out.println("Ogrencini adını giriniz:");
                    String sad=klavye.next();
                    System.out.println("Ogrenini soyadını giriniz:");
                    String ssoyad=klavye.next();
                    System.out.println("Ogrencinin vize notunu giriniz: ");
                    int svize=klavye.nextInt();
                    System.out.println("Ogrencinin genel sınav notunu giriniz: ");
                    int sgenel=klavye.nextInt();
                    ogrenciler.sonaEkle(sno, sad, ssoyad, svize, sgenel);
                    break;
                    
                case 3:
                    System.out.println("Ogrencinin numarasını giriniz:");
                    int ano=klavye.nextInt();
                    System.out.println("Ogrencini adını giriniz:");
                    String aad=klavye.next();
                    System.out.println("Ogrenini soyadını giriniz:");
                    String asoyad=klavye.next();
                    System.out.println("Ogrencinin vize notunu giriniz: ");
                    int avize=klavye.nextInt();
                    System.out.println("Ogrencinin genel sınav notunu giriniz: ");
                    int agenel=klavye.nextInt();
                    System.out.println("Ogrenciyi eklemek istediginiz sırayı giriniz: ");
                    int sira=klavye.nextInt();
                    ogrenciler.arayaEkle(ano, aad, asoyad, avize, agenel, sira);
                     break;
                     
                case 4:
                    ogrenciler.listele();
                    break;
                    
                case 5:
                    ogrenciler.bastanSil();
                    break;
                    
                case 6:
                    ogrenciler.sondanSil();
                    break;
                    
                case 7:
                    System.out.println("Silmek istedigin ogrencinin numarasını giriniz");
                    int sil_no=klavye.nextInt();
                    ogrenciler.numaradanSil(sil_no);
                    break;
                    
                case 8:
                    System.out.println("Bilgilerini istediginiz ogrencini numarasını giriniz:");
                    int no=klavye.nextInt();
                    ogrenciler.ogrenciBilgileri(no);
                    break;
                    
                case 9:
                    int sayi=ogrenciler.ogrenciSayisi();
                    System.out.println("Listedeki ogrenci sayisi:"+sayi);
                    break;
                    
                case 10:
                    ogrenciler.tekCift();
                    break;
                    
                case 11:
                    ogrenciler.ortalamaBul();
                    break;
                    
                case 12:
                    ogrenciler.dusukGenel();
                    break;
                    
                    
                    
                    
            }
    
    
}while (secim!=0) ;           
            
        }
    }
    
    

