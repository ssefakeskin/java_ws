package AhmetCinar;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class AhmetCinar_3 {//veli.txt dosyasına 1 le 300 aralığında 13 e bölünenleri yazdır.
    public static void main(String[] args) throws FileNotFoundException {
        File f =new File("veli.txt");
        PrintWriter pwr= new PrintWriter(f);
        for (int i = 1; i < 300; i++) {
            if (i%13==0) {
                pwr.println(i);
            }
        }
        pwr.close();
                
    }
    
}
