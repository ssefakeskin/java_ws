package pkgbreak.continuekullanımı;

public class ContinueKullanımı {
    public static void main(String[] args) {
   //continue kullanımı---> Döngüyü sadece 1 kereye mahsus kırar...
   //1 2 3 4 5 6  (7,8)  9 10
        for (int i = 1; i <= 10; i++) {
            if (i==7 || i==8) {
                continue;//anahtar kelimenin altındaki hiçbir kodu çalışttırmadı ve föngüde çıkmadı bir kereye mahsus döngüyü kırdı
            }
            System.out.println(i);
        }
        
    }
    
}
