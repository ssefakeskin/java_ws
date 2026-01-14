package dersornekleri;

public class DersOrnekleri15 {
    public static void main(String[] args) {
        int sayi=1000+(int)(Math.random()*1001);
       int basamak,temp=sayi;
        while (temp>0) {            
         basamak=temp%10;
            if ( basamak!=0 && sayi%basamak==0) {
                System.out.println(basamak);
            }
            temp=temp/10;
        }
       
    }
    
}
