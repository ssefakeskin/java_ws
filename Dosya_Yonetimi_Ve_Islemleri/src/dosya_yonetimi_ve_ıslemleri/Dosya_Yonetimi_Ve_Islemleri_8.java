package dosya_yonetimi_ve_ıslemleri;

import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

public class Dosya_Yonetimi_Ve_Islemleri_8 {
    public static void main(String[] args) {
        Scanner k =new Scanner(System.in);
        System.out.println("Dosya adı gir:");
        String fileName=k.nextLine();
        try {
            PrintWriter p=new PrintWriter;
            (new FileOutputStream(fileName,true));
            System.out.println("dosyaya yazmak icin metin gir.cikmak icin exit yaz");
            while (true) {                
                String input=k.nextLine();
                if ("EXIT".equalsIgnore   break;
                }
                p.println(input);
            }
            p.close();
            System.out.println("y"
                    + "+"
                    + "azma islemi tamamlandi");
        }
    }
    
}
 