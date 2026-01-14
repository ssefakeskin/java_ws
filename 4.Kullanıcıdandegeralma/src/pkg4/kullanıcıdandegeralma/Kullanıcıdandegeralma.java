package pkg4.kullanıcıdandegeralma;

import java.util.Scanner;

public class Kullanıcıdandegeralma {
    public static void main(String[] args) {
        
     //kullanıcıdan değer alma nasıl yapılır
     //scanner
     //import : dahil etmek
     
    /* nextLine() -> String
     nextInt() -> Integer
     nextByte() ->Byte
     nextFloat() ->Float
     nextDouble() -> Double        
     */
      Scanner scanner = new Scanner(System.in);
        
       /*   System.out.println("Adınızı girin");
        
        String isim = scanner.nextLine();
        //kullanıcının girdiği değer nextline ile yakalanır ve stringe döner
        //değişken üstünde tutmak için String ile değeri tut tutmaazsan kaybedersin
        
        System.out.println("Soyadınızı Giriniz");
        
        String soyisim = scanner.nextLine();
         System.out.println("Adınız ve Soyadınız : " +isim +soyisim);
       */
     
       /* System.out.println("Yasinizi giriniz; ");
       
     int yas= scanner.nextInt();
        System.out.println("yasiniz: " +yas);
        */
      
        System.out.print("Kilonuzu giriniz: ");
       double kilo=scanner.nextDouble();
        System.out.println("kilonuz:"+kilo); 
       
       
     
      
     
     
     
     
     
     
     
    }
    
}
