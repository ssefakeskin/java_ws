package AhmetCinar;

public class AhmetCinar_1 {
    public static void main(String[] args) {
    //kendisine parametre olarak gelen string dizisi içinde a. en uzun stringi bulup
    //ekrana yazdıran geri dçndüren
    String[] s={"ali","osman","veli","mehmet","taner"};
    bul(s);
    
    }
 public static void bul(String[] s){
     int e=s.length;//s iin eleman sayısı
     int boy=s[0].length();//bir stringin karakter sayısını verir
     for (int i = 1; i < e; i++) {
         if (s[i].length()>=boy) {
             boy=s[i].length();
         }
         
     }
     System.out.println(boy);
 }   
    
}
