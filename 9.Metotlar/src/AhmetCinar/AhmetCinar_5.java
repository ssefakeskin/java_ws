package AhmetCinar;

//parametre olarak gelen tek boyutla string içinde en uzun karaktere sahip stringi bulup ekrana yazan rekürsif
public class AhmetCinar_5 {
    public static String kelime="";
    public static String en_uzun_stringi_bul(String[] s,int uzun,int i){
        if(i>=s.length) return kelime;
        if(uzun<=s[i].length()){kelime=s[i];uzun=s[i].length();return en_uzun_stringi_bul(s, uzun, ++i);}
        
        else return en_uzun_stringi_bul(s, uzun, ++i);
    }
    
    public static void main(String[] args) {
        String[] s={"ali","veli," ,"osman","haticde","abdullah","ayse"};
        String text=en_uzun_stringi_bul(s,s[0].length(),0);
        System.out.println("En uzun string " +text+" dir");
        
    }
    
}
