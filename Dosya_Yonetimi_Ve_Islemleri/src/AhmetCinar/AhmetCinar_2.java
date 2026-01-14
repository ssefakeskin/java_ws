package AhmetCinar;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class AhmetCinar_2 {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        //ali.txt dosyasına 1-10 a kadar sayıları yaz satır satır
       /* File f=new File("ali.txt");
        PrintWriter pr=new PrintWriter(f);
        for (int i = 0; i < 10; i++) {
            pr.println(i);
        }
        pr.println("bilgisayar muhendisligi");
        pr.close();
        */
       
       //hdd de var olan ali.txt dosyasının sonuna yaz okulu ifadesini yazdır
       
       File f=new File("ali.txt");//file writer dosya sonundaki ifadeleri destekler daha rahat
        FileWriter fw=new FileWriter(f,true);//dosyaya ilave etme işlemi yapar Append(dosya güncelleme) işlemi yapar
        fw.write("yaz okulu");
       fw.close();
       PrintWriter pr=new PrintWriter(f);//pr de append işlemi yok dosyayı baştan yazar önceki bilgiler silinir
        for (int i = 100; i < 1000; i+=100) {
            pr.print(i+" ");
        }
        pr.close();
        
    }
    
}
