package pkg9.metotlar;

public class soresta4 {
    public static void main(String[] args) {
            //kendisine parametre olarak gelen stringteki küçük karakterlerin sayısını geri döndüren methodu yazınız.
            kucukHarfSayisi("SeSdsssssssS");
    }
    public static int kucukHarfSayisi(String cümle){
        int sayac=0;
        String cümleKucuk=cümle.toLowerCase();
        for (int i = 0; i < cümle.length(); i++) {
            if (cümle.charAt(i)==cümleKucuk.charAt(i)) {
                sayac++;
            }
            else
                continue;
        }
        
        System.out.println("Kucuk harf sayisi: "+sayac);
        
        
        return sayac;
    }
    
}
