package dersornekleri;

public class DersOrnekleri13 {
    public static void main(String[] args) {
        int sayi=10+(int)(Math.random()*9991);
        int basamak,toplam=0,temp=sayi;
        while (sayi>0) {            
            basamak=sayi%10;
            toplam+=basamak;
            sayi=sayi/10;
        }
        System.out.println(temp+"Sayisinin Basamaklari Toplami:"+toplam);
    }
    
}
