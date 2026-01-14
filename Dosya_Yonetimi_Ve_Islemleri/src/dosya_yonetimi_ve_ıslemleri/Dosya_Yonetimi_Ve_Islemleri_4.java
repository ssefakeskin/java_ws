package dosya_yonetimi_ve_ıslemleri;

import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class Dosya_Yonetimi_Ve_Islemleri_4 {
    public static void main(String[] args) {
        //klavyeden girilen 10 tane sayıyı sayi.text yazan program
         try{
             File dosya=new File("sayilar.txt");
             PrintWriter dosyayaz=new PrintWriter(dosya);
             Scanner k =new Scanner(System.in);
             int yazılacak;
            for (int i = 0; i < 10; i++) {
                System.out.println((i+1)+".sayıyı giriniz:");
                yazılacak=k.nextInt();
                dosyayaz.println(yazılacak);
            }
            dosyayaz.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    }
    

