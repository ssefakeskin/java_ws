package AhmetCinar1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class dosyaislemleri {
    
    public static void olustur() throws FileNotFoundException{
        File fx=new File("ali.txt");
        PrintWriter pr=new PrintWriter(fx);
        int t;
        for (int i = 0; i < 100; i++) {
            t=(int)(Math.random()*1000);
            pr.println(t);
        }
        pr.close();
    }    
    
    public static void bul() throws FileNotFoundException{
        
        File fx2=new File("SAYI17.txt");
        PrintWriter pr2 =new PrintWriter(fx2);
        File fx1=new File("ali.txt");
        
       Scanner k=new Scanner(fx1);
       int t;
        while (k.hasNext()) {//dosya sonuna kadar işlem yapar  
            t=k.nextInt();
            if (t%17==0) {
                pr2.println(t);
                
            }
          
            
        }
          pr2.close();
            k.close();
        
        
    }
    public static void main(String[] args) throws FileNotFoundException {
        //ali.txt dosyasına 100 adet rastgele 1-1000 arasında tamsayı yazılıyor
        //bu dosya içindeki sayılar üzerinde 17 e bölünebilenleri SAYI7.txt dosyasına yazan
        olustur();
        bul();
    }
    
}
