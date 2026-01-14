package dosya_yonetimi_ve_ıslemleri;

import java.io.FileWriter;
import java.io.PrintWriter;

public class Dosya_Yonetimi_Ve_Islemleri_5 {
    public static void main(String[] args) {
        int[] sayilar={1,67,8,4,9,54,43,98,12};
        String ciftDosya="cift.txt";
        String tekDosya="tek.text";
        try{
            PrintWriter ciftWriter=new PrintWriter(new FileWriter(ciftDosya));
            PrintWriter tekWriter=new PrintWriter(new FileWriter(tekDosya));
            for (int i = 0; i < sayilar.length; i++) {
                if (sayilar[i]%2==0) {
                    ciftWriter.println(sayilar[i]);
                }
                else
                    tekWriter.println(sayilar[i]);
            }
            ciftWriter.close();
            tekWriter.close();;
            System.out.println("sayılar başarıyla dosyalara aktarıldır");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        
        
    }
    
}
