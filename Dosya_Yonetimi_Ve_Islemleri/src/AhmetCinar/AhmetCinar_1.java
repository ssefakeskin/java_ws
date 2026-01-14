package AhmetCinar;

import java.util.Scanner;

public class AhmetCinar_1 {
    //kullanıcıdan kaynaklanan hataları kontrol eder
    
    public static void main(String[] args) {
    //try catch uygulamasi
    Scanner k =new Scanner(System.in);
        int a,b;
        System.out.println("iki adet sayı giriniz");
        try{
        a=k.nextInt();
        b=k.nextInt();
        System.out.println(a+b);
        }
        catch(Exception e){
            System.out.println("Lutfen dogru gir");
            System.out.println("Siz "+e+" turunde bir exception aldınız");
        }
        
    }
   
}
