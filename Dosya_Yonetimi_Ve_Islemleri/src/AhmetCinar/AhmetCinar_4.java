package AhmetCinar;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class AhmetCinar_4 {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        //veli.txt dosyasındaki bilgileri okuyup ekraba yazan program
        File f =new File("veli.txt");
        Scanner k =new Scanner(f);//dosyadan okumak için
        int a;
        while (k.hasNext()) {//dosya sonuna gelinmiş mi            
            a=k.nextInt();//tipini biliyoruz,bilmiyorsak kesinlikle string okunur sonrasnda Integer.parseInt(str) gibi dönüşüm
            System.out.println(a);
        }
        /*int t=k.nextInt();//13 değerini aldı
        int kk=k.nextInt();//26 değerini aldı
        System.out.println(t);
        System.out.println(kk);
          */      k.close();
          
          FileWriter ff=new FileWriter(f,true);
          ff.write("Dosya sonuna ilave yapalım mı");
          ff.close();
          //diğer dosya okuma nesnesi FileReader,BufferedReader nesnesi
                
    }
    
}
