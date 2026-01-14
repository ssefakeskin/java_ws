package pkg2.pkg1_vize__hazırlık;

// Ağaç düğümü sınıfı (bağlı listteki dugum gibi)
class Dugum {
    int icerik;      // Düğümün değeri
    Dugum sol;       // Sol çocuk düğümü
    Dugum sag;       // Sağ çocuk düğümü
    
    // Yapıcı metod - yeni düğüm oluşturur
    Dugum(int icerik) {
        this.icerik = icerik;  // Gelen değeri düğüme ata
        sol = null;             // Sol çocuk başlangıçta boş
        sag = null;             // Sağ çocuk başlangıçta boş
    }
}

public class ikiliAramaAgaci {
    Dugum kok = null;  // Ağacın başlangıç noktası (bağlı listteki bas gibi)
    
    // ==================== ARAMA ====================
    // Ağaçta eleman var mı kontrol eder
    boolean ara(int eleman) {
        Dugum temp = kok;  // Aramaya kökten başla
        
        // Ağacın sonuna kadar ara
        while (temp != null) {
            // Eleman bulundu!
            if (temp.icerik == eleman) {
                return true;  // Bulundu, true döndür
            }
            
            // Aranan eleman küçükse sola git
            if (eleman < temp.icerik) {
                temp = temp.sol;  // Sol alt ağaca geç
            } 
            // Aranan eleman büyükse sağa git
            else {
                temp = temp.sag;  // Sağ alt ağaca geç
            }
        }
        
        return false;  // Ağaç bitti, eleman yok
    }
    
    // ==================== EKLEME ====================
    // Ağaca yeni eleman ekler
    void ekle(int eleman) {
        Dugum yeni = new Dugum(eleman);  // Yeni düğüm oluştur
        
        // Ağaç boşsa kök yap
        if (kok == null) {
            kok = yeni;     // Yeni düğüm kök oldu
            return;         // İşlem bitti, çık
        }
        
        // Ağaç doluysa, eklenecek yeri bul
        Dugum temp = kok;  // Kökten başla
        
        // Sonsuz döngü (uygun yer bulunca return ile çıkılacak)
        while (true) {
            // Eleman küçükse sola ekle
            if (eleman < temp.icerik) {
                // Sol boşsa buraya ekle
                if (temp.sol == null) {
                    temp.sol = yeni;  // Sol çocuk yap
                    return;           // İşlem bitti, çık
                }
                temp = temp.sol;  // Sol dolu, sola ilerle
            } 
            // Eleman büyük/eşitse sağa ekle
            else {
                // Sağ boşsa buraya ekle
                if (temp.sag == null) {
                    temp.sag = yeni;  // Sağ çocuk yap
                    return;           // İşlem bitti, çık
                }
                temp = temp.sag;  // Sağ dolu, sağa ilerle
            }
        }
    }
    
    // ==================== SİLME ====================
    // Ağaçtan eleman siler (ana metod)
    void sil(int eleman) {
        kok = silYardimci(kok, eleman);  // Yardımcı metodu çağır, kökü güncelle
    }
    
    // Silme işlemini yapan recursive yardımcı metod
    Dugum silYardimci(Dugum temp, int eleman) {
        // Ağaç boş veya eleman yok
        if (temp == null) {
            return null;  // null döndür
        }
        
        // Aranan eleman küçükse sol alt ağaçta ara
        if (eleman < temp.icerik) {
            temp.sol = silYardimci(temp.sol, eleman);  // Sol alt ağaçta sil
        } 
        // Aranan eleman büyükse sağ alt ağaçta ara
        else if (eleman > temp.icerik) {
            temp.sag = silYardimci(temp.sag, eleman);  // Sağ alt ağaçta sil
        } 
        // Eleman bulundu! Şimdi silelim
        else {
            // DURUM 1: Çocuk yok (yaprak düğüm)
            if (temp.sol == null && temp.sag == null) {
                return null;  // Düğümü tamamen sil (null döndür)
            }
            
            // DURUM 2: Sadece sağ çocuk var
            if (temp.sol == null) {
                return temp.sag;  // Sağ çocuğu yerine koy
            }
            
            // DURUM 3: Sadece sol çocuk var
            if (temp.sag == null) {
                return temp.sol;  // Sol çocuğu yerine koy
            }
            
            // DURUM 4: İki çocuk var (en zor durum!)
            // Sol alt ağacın en büyük elemanını bul
            Dugum enBuyuk = temp.sol;  // Sol çocuktan başla
            
            // Sağa sağa git (en büyük en sağda)
            while (enBuyuk.sag != null) {
                enBuyuk = enBuyuk.sag;  // Sağa ilerle
            }
            
            // En büyük elemanın değerini şu anki düğüme kopyala
            temp.icerik = enBuyuk.icerik;  // Değer değişimi
            
            // Sol alt ağaçtan en büyük elemanı sil
            temp.sol = silYardimci(temp.sol, enBuyuk.icerik);
        }
        
        return temp;  // Güncellenmiş düğümü döndür
    }
    
    // ==================== INORDER (Sol-Kök-Sağ) ====================
    // Ağacı küçükten büyüğe sıralı yazdırır
    void inOrder() {
        inOrderYardimci(kok);  // Yardımcı metodu çağır
        System.out.println();   // Satır sonu
    }
    
    // InOrder için recursive yardımcı metod
    void inOrderYardimci(Dugum temp) {
        // Düğüm varsa işlem yap
        if (temp != null) {
            inOrderYardimci(temp.sol);           // 1. ÖNCE SOL alt ağacı yazdır
            System.out.print(temp.icerik + " "); // 2. SONRA KÖK'ü yazdır
            inOrderYardimci(temp.sag);           // 3. EN SON SAĞ alt ağacı yazdır
        }
        // temp null ise hiçbir şey yapma
    }
    
    // ==================== PREORDER (Kök-Sol-Sağ) ====================
    // Ağacı kökten başlayarak yazdırır
    void preOrder() {
        preOrderYardimci(kok);  // Yardımcı metodu çağır
        System.out.println();    // Satır sonu
    }
    
    // PreOrder için recursive yardımcı metod
    void preOrderYardimci(Dugum temp) {
        // Düğüm varsa işlem yap
        if (temp != null) {
            System.out.print(temp.icerik + " "); // 1. ÖNCE KÖK'ü yazdır
            preOrderYardimci(temp.sol);           // 2. SONRA SOL alt ağacı yazdır
            preOrderYardimci(temp.sag);           // 3. EN SON SAĞ alt ağacı yazdır
        }
    }
    
    // ==================== POSTORDER (Sol-Sağ-Kök) ====================
    // Ağacı yapraklardan başlayarak yazdırır
    void postOrder() {
        postOrderYardimci(kok);  // Yardımcı metodu çağır
        System.out.println();     // Satır sonu
    }
    
    // PostOrder için recursive yardımcı metod
    void postOrderYardimci(Dugum temp) {
        // Düğüm varsa işlem yap
        if (temp != null) {
            postOrderYardimci(temp.sol);           // 1. ÖNCE SOL alt ağacı yazdır
            postOrderYardimci(temp.sag);           // 2. SONRA SAĞ alt ağacı yazdır
            System.out.print(temp.icerik + " ");   // 3. EN SON KÖK'ü yazdır
        }
    }
    
    // ==================== MAIN - TEST ====================
    public static void main(String[] args) {
        // Yeni ağaç oluştur
        ikiliAramaAgaci agac = new ikiliAramaAgaci();
        
        // Elemanları ekle
        agac.ekle(50);  // Kök eleman
        agac.ekle(30);  // 50'den küçük, sola
        agac.ekle(20);  // 30'dan küçük, sola
        agac.ekle(40);  // 30'dan büyük, sağa
        agac.ekle(70);  // 50'den büyük, sağa
        agac.ekle(60);  // 70'den küçük, sola
        agac.ekle(80);  // 70'den büyük, sağa
        
        // Ağaç yapısı:
        //       50
        //      /  \
        //     30   70
        //    / \   / \
        //   20 40 60 80
        
        // InOrder yazdır (sıralı: küçükten büyüğe)
        System.out.print("InOrder (Sıralı):   ");
        agac.inOrder();    // Çıktı: 20 30 40 50 60 70 80
        
        // PreOrder yazdır (kök önce)
        System.out.print("PreOrder (Kök önce): ");
        agac.preOrder();   // Çıktı: 50 30 20 40 70 60 80
        
        // PostOrder yazdır (kök en son)
        System.out.print("PostOrder (Kök son): ");
        agac.postOrder();  // Çıktı: 20 40 30 60 80 70 50
        
        // Arama testi
        System.out.println("\n40 var mı? " + agac.ara(40));  // true
        System.out.println("25 var mı? " + agac.ara(25));    // false
        
        // Silme işlemi
        System.out.println("\n50'yi siliyoruz (iki çocuklu düğüm)...");
        agac.sil(50);  // İki çocuklu düğüm silme
        
        // Silme sonrası yazdır
        System.out.print("InOrder:   ");
        agac.inOrder();    // Çıktı: 20 30 40 60 70 80
        
        // 20'yi sil (yaprak düğüm)
        System.out.println("\n20'yi siliyoruz (yaprak düğüm)...");
        agac.sil(20);
        
        System.out.print("InOrder:   ");
        agac.inOrder();    // Çıktı: 30 40 60 70 80
        
        // 70'i sil (iki çocuklu)
        System.out.println("\n70'i siliyoruz (iki çocuklu)...");
        agac.sil(70);
        
        System.out.print("InOrder:   ");
        agac.inOrder();    // Çıktı: 30 40 60 80
    }
}


/*
```

## Çıktı:
```
InOrder (Sıralı):   20 30 40 50 60 70 80 
PreOrder (Kök önce): 50 30 20 40 70 60 80 
PostOrder (Kök son): 20 40 30 60 80 70 50 

40 var mı? true
25 var mı? false

50'yi siliyoruz (iki çocuklu düğüm)...
InOrder:   20 30 40 60 70 80 

20'yi siliyoruz (yaprak düğüm)...
InOrder:   30 40 60 70 80 

70'i siliyoruz (iki çocuklu)...
InOrder:   30 40 60 80
*/