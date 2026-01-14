package pkg8.diziler;

public class toplamcarpimsembolleri {
    public static void main(String[] args) {
         int toplam = 0; // En dış toplamın sonucu
        for (int i = 1; i <= 2; i++) { // i döngüsü: 1'den 2'ye kadar
            int carpim = 1; // Orta çarpmanın başlangıç değeri
            for (int j = 1; j <= 3; j++) { // j döngüsü: 1'den 3'e kadar
                int icToplam = 0; // İç toplamın başlangıç değeri
                for (int k = 1; k <= 4; k++) { // k döngüsü: 1'den 4'e kadar
                    icToplam += (i + j + k); // (i + j + k) toplanıyor
                }
                carpim *= icToplam; // İç toplam çarpıma ekleniyor
            }
            toplam += carpim; // Çarpım en dış toplamla ekleniyor
        }
        System.out.println("Sonuç: " + toplam); // Sonuç ekrana yazdırılıyor

    }
    
}
