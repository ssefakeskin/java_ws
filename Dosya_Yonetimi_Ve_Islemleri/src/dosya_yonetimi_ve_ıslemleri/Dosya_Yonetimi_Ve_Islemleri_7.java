package dosya_yonetimi_ve_ıslemleri;

import java.io.File;
import java.util.Scanner;

public class Dosya_Yonetimi_Ve_Islemleri_7 {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        String folderPatch=scanner.nextLine();
        File folder= new File(folderPatch);
        
        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("Gecersiz klasor yolu");
            return;
        }
        File[] files=folder.listFiles();
        if (files==null || files.length==0) {
            System.out.println("Klasorda dosya bulunamadı");
            return;
        }
        System.out.println("Dosyalar icin yeni bir isim formatı girin:");
        String newNameFormat=scanner.nextLine();
        int count=1;
        for (File file : files) {
            if (file.isFile()) {//dosya mı diye kontrol  eder 
                String uzanti="";
                int dotIndex=file.getName().lastIndexOf(".");
                if (dotIndex>0) {
                    uzanti=file.getName().substring(dotIndex);
                }
                String newName=newNameFormat+count +uzanti;
                File newFile=new File(folder,newName);
                if (file.renameTo(newFile)) {
                    System.out.println(file.getName()+"-->"+newFile.getName());
                }
                else
                    System.out.println("ad degistirilemedi:"+file.getName());
            }
            count++;
            
        }
           scanner.close();
    }
 
}
