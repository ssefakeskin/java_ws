package pkg9.metotlar;
import java.util.Arrays;
public class soresta7 {
    public static void main(String[] args) {
    //soru1:KLavyeden girilen iki stringin karakterleri arasında yerleri aynı olmak şartıyla
    //birbirinden farklı olan karakterleri birleştirip geri döndüren methodu çalışır şekilde
    //(main programını yazarak) gerçekleştiriniz.
    //NOT: Stringler eşit uzunluktadır!
System.out.println(farklılarıBirlestir("malsın", "malsin"));
    }
   public static String farklılarıBirlestir(String mesaj1,String mesaj2){
       String sonuc="";
       for (int i = 0; i < mesaj1.length(); i++) {
           if (mesaj1.charAt(i)!=mesaj2.charAt(i)) {
               sonuc+=mesaj1.charAt(i)+""+mesaj2.charAt(i);
           }
           else
               continue;
       }
       
       
       return sonuc;
       
   } 
    
    
    
    
}
