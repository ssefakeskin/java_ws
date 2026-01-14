package dosya_yonetimi_ve_ıslemleri;

import java.io.File;

public class Dosya_Yonetimi_Ve_Islemleri_1 {

    public static void main(String[] args) {
        File dosya=new File("dosya.txt");
        try{
            if (!dosya.exists()) {
                dosya.createNewFile();
            }
            System.out.println("Dosya Boyutu:"+dosya.length());
            System.out.println("Dosya adı:"+dosya.getName());
            System.out.println("Dosya yolu"+dosya.getPath());//gçreceli olarak verilen tam adresi gönderir D:// olsaydı D:// ile yazıcaktı
            System.out.println("Dosyanın tam yolu:"+dosya.getAbsolutePath());
            System.out.println("Dosya okunabilir mi?:"+dosya.canRead());
            System.out.println("Dosya yazılabilir mi?:"+dosya.canWrite());
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
        
        
        
        
        
    }
    
}
