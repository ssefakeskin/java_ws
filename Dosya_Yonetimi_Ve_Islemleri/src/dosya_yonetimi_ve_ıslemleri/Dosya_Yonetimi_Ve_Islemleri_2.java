package dosya_yonetimi_ve_ıslemleri;

import java.io.File;
import java.util.Scanner;

public class Dosya_Yonetimi_Ve_Islemleri_2 {
    public static void main(String[] args) {
        Scanner klavye =new Scanner(System.in);
        File klasor;
        String dosya="D:\\deneme\\";
        do {            
            System.out.println("1-Dosya Ekle");
            System.out.println("2-Dosya Sil");  
            System.out.println("3-Dosya Listele");  
            System.out.println("4-Çıkış");
            System.out.println("Seçiminiz: ");
            int secim=klavye.nextInt();
            klavye.nextLine();
            if (secim==1) {
                System.out.println("Dosya adı gir:");
                String ad=klavye.nextLine();
                try{
                    klasor=new File(dosya+ad+".txt");
                    if (!klasor.exists()) {
                        klasor.createNewFile();
                    }
                }catch(Exception e){
                    System.out.println("");
                }            
                            
            }else if (secim==2) {
                System.out.println("Silinecek dosya adı gir:");
                String dosyaadi=klavye.nextLine();
                klasor=new File(dosya+dosyaadi+".txt");
                if (klasor.exists()) {
                    klasor.delete();
                    System.out.println("Dosya silindi.");
                }
            }else if (secim==3) {
                klasor=new File(dosya);
                File[] list=klasor.listFiles();
                for (int i = 0; i < list.length; i++) {
                    System.out.println(list[i].getName());
                    
                }
            }else if (secim==4) {
                break;
            }else{
                System.out.println("Yanlış secim");
            }
        } while (true);            
            
        
        
        
    }
    
}
