package dosya_yonetimi_ve_ıslemleri;

import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;

public class Dosya_Yonetimi_Ve_Islemleri_6 {
    public static void main(String[] args) {
        File dosya =new File("buyuk.txt");
        PrintWriter p=null;
        int[][] matris={{1,23,4},{46,9,87},{2,4,87}};
        try{
            if (!dosya.exists()) {
                dosya.createNewFile();
            }
            p=new PrintWriter(new FileOutputStream(dosya,false));
            for (int i = 0; i < matris.length; i++) {
                int enb =matris=[0][0];
                for (int j = 0; j < matris[i].length; j++) {
                    if (matris[i][j>enb]) 
                        enb=matris[i][j];
                    
                }
                p.println(enb);
            }
            p.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
}
