package dersornekleri;

import java.util.Scanner;

public class DersOrnekleri3 {
    public static void main(String[] args) {
     // (int) (min+Math.random()*(max-min+1);
Scanner k=new Scanner(System.in);//döngü içine değişken tanımlamak boşuna yer kaplar
//ekranan sıfır yazana kadar girilenlerin toplamınnı bulan
int toplam=0,sayi;
while(true){
   sayi= k.nextInt();
    if (sayi==0) {
        break;
    }
    else 
        toplam+=sayi;                    //break bloğu kapatır  ama soutu yazıdırır
}                                        //System.exit(0); olsaydı soutu yazdırmazdı
                                         //ondalıklı sayılarda değer eşitliği konrol edil
        System.out.println("...");
     
     
     
    }
}
