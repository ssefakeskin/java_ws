package dosya_yonetimi_ve_ıslemleri;

import java.io.File;
import java.io.PrintWriter;
import java.util.Random;

public class Dosya_Yonetimi_Ve_Islemleri_3 {
    public static void main(String[] args) {
        try{
            File dosya=new File("sayilar.txt");
            PrintWriter dosyayaz=new PrintWriter(dosya);
            Random r=new Random();
            for (int i = 0; i < 100; i++) {
                dosyayaz.println(r.nextInt(1+100));
            }
            dosyayaz.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
}
