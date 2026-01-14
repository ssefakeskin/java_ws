package stringlerleaalıştırma;
public class StringlerleaAlıştırma {
    public static void main(String[] args) {
        String mesaj="Bugün hava çok güzel.";
        System.out.println(mesaj);//Bugün hava çok güzel
        System.out.println("Elaman Sayisi: "+mesaj.length());//20
        System.out.println("5.Elaman: "+mesaj.charAt(4));//n
        System.out.println(mesaj.concat(" Yaşasın!"));//Bugün hava çok güzel Yaşasın//yeni string oluşturur mesaj değişkenini değiştirmez
        System.out.println(mesaj.startsWith("B"));//B ile başlıyorsa true döndürür
        System.out.println(mesaj.endsWith("."));//. ile bitiyorsa true döndürür
        char[] karakterler=new char[5];
        mesaj.getChars(0,5,karakterler,0);//0 dahhile değil 5 e kadar olan elamanları al karaktere ata 0 dan itibaren aktar  
        System.out.println(karakterler);//Bugün
        System.out.println(mesaj.indexOf('a'));//0 dan başlar a nıın kaçıncı elamanda olduğunu bulur-->7 çıkar
        System.out.println(mesaj.indexOf("av"));//0 dan başlar av "ın" kaçıncı elamanda olduğunu bulur-->7 çıkar
        System.out.println(mesaj.lastIndexOf('a'));//sondan başlar a nin kaçıncı elemanda olduğunu bulur-->9 çıkar
        String yeniMesaj= mesaj.replace(' ','-');
        System.out.println(yeniMesaj);//boşluklara '-' koyar
        System.out.println(mesaj.substring(2));//0 1 2.index dahil ondan sonrasını alır
        System.out.println(mesaj.substring(2,4));//2 dahil ikiden başla 4 e kadar--->gü
        for (String kelime:mesaj.split(" ")) {
            System.out.println(kelime);//tüm kelimeleri boşluğa göre ayırır
        }
        System.out.println(mesaj.toLowerCase());// tüm harfleri küçük harfe çevirir
        System.out.println(mesaj.toUpperCase());// tüm harfleri büyük harfe çevirir
        System.out.println(mesaj.trim());//başta ve sonda boşluk varsa boşlukları siler
        
        
        
        
        
        
        
        
    }
    
}
