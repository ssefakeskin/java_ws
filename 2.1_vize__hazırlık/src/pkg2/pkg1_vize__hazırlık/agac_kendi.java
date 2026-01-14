package pkg2.pkg1_vize__hazırlık;

/**
 * VIZE NOTU 1: Düğüm (Node) yapısı ağacın temel taşıdır. 
 * Her düğüm bir veri (icerik) ve iki adet adres (sol, sag) tutar.
 */
class dugum {
    int icerik;
    dugum sol;
    dugum sag;

    public dugum(int icerik) {
        this.icerik = icerik;
        this.sol = null; // Yeni oluşturulan düğümün kolları başlangıçta boştur.
        this.sag = null;
    }
}

public class agac_kendi {
    dugum kok = null; // Ağacın başlangıç noktası.

    /**
     * ARAMA (Search): Iterative (Döngü ile)
     * Mantık: Aranan sayı mevcut düğümden küçükse sola, büyükse sağa git.
     * Karmaşıklık: Ortalama O(log n)
     */
    boolean ara(int eleman) {
        dugum tmp = kok; 
        while (tmp != null) {
            if (tmp.icerik == eleman) return true; // Eleman bulundu.
            
            if (eleman < tmp.icerik) {
                tmp = tmp.sol; // Aranan küçük, sola yönlen.
            } else {
                tmp = tmp.sag; // Aranan büyük, sağa yönlen.
            }
        }
        return false; // null'a ulaşıldıysa eleman yoktur.
    }

    /**
     * EKLEME (Insert): Iterative
     * Kendi Notun: Önce yerini bul, sonra uygun boşluğa (null) yerleştir.
     */
    void ekle(int icerik) {
        dugum yd = new dugum(icerik);
        if (kok == null) {
            kok = yd; // Ağaç boşsa ilk eleman kök olur.
            return;
        }
        dugum tmp = kok;
        while (true) {
            if (icerik > tmp.icerik) { // Büyükse sağa
                if (tmp.sag == null) {
                    tmp.sag = yd; // Boşluk bulduk, bağla.
                    return;
                }
                tmp = tmp.sag;
            } else { // Küçükse sola
                if (tmp.sol == null) {
                    tmp.sol = yd; // Boşluk bulduk, bağla.
                    return;
                }
                tmp = tmp.sol;
            }
        }
    }

    /**
     * SİLME (Delete): Recursive
     * VIZE NOTU 2: Silme işlemi 3 durumdan oluşur.
     * 1. Yaprak düğüm (Çocuk yok) -> Direkt sil.
     * 2. Tek çocuklu düğüm -> Çocuğu dedeye bağla.
     * 3. İki çocuklu düğüm -> Sol alt ağacın EN BÜYÜĞÜNÜ (Predecessor) yerine koy.
     */
    void sil(int icerik) {
        kok = silYardimci(kok, icerik);
    }

    dugum silYardimci(dugum kok, int icerik) {
        if (kok == null) return null;

        // --- ADIM 1: Silinecek elemanı bul ---
        if (icerik < kok.icerik) {
            kok.sol = silYardimci(kok.sol, icerik);
        } else if (icerik > kok.icerik) {
            kok.sag = silYardimci(kok.sag, icerik);
        } 
        // --- ADIM 2: Eleman bulundu, şimdi sil ---
        else {
            // Durum 1 ve 2: Sol veya Sağ boşsa (veya ikisi de boşsa)
            if (kok.sol == null) return kok.sag;
            if (kok.sag == null) return kok.sol;

            // Durum 3: İki çocuk varsa
            // Solun en büyüğünü vekil seçiyoruz (Predecessor)
            kok.icerik = enBuyukDeger(kok.sol);
            // Vekili eski yerinden temizle
            kok.sol = silYardimci(kok.sol, kok.icerik);
        }
        return kok;
    }

    // Silme için yardımcı: Sol alt ağacın en sağındaki düğümü bulur.
    int enBuyukDeger(dugum kok) {
        int max = kok.icerik;
        while (kok.sag != null) {
            kok = kok.sag;
            max = kok.icerik;
        }
        return max;
    }

    /**
     * GEZİNTİLER (Traversals)
     * Mantık Ezberleme: Kök nerede yazdırılıyor?
     * Pre (Önce) -> Kök başta.
     * In (İçinde) -> Kök ortada.
     * Post (Sonra) -> Kök sonda.
     */
    
    // InOrder: Sol - KÖK - Sağ -> Küçükten büyüğe sıralar.
    void inOrder() {
        inOrderYardimci(kok);
        System.out.println();
    }

    void inOrderYardimci(dugum tmp) {
        if (tmp != null) {
            inOrderYardimci(tmp.sol);
            System.out.print(tmp.icerik + " ");
            inOrderYardimci(tmp.sag);
        }
    }

    // PreOrder: KÖK - Sol - Sağ -> Ağaç yapısını yukarıdan aşağı listeler.
    void preOrder() {
        preOrderYardimci(kok);
        System.out.println();
    }

    void preOrderYardimci(dugum tmp) {
        if (tmp != null) {
            System.out.print(tmp.icerik + " ");
            preOrderYardimci(tmp.sol);
            preOrderYardimci(tmp.sag);
        }
    }

    // PostOrder: Sol - Sağ - KÖK -> En son ana kökü yazar.
    void postOrder() {
        postOrderYardimci(kok);
        System.out.println();
    }

    void postOrderYardimci(dugum tmp) {
        if (tmp != null) {
            postOrderYardimci(tmp.sol);
            postOrderYardimci(tmp.sag);
            System.out.print(tmp.icerik + " ");
        }
    }

    public static void main(String[] args) {
        agac_kendi agac = new agac_kendi();
        
        // Ağaç yapısı:
        //        50
        //       /  \
        //      30   70
        //     / \   / \
        //    20 40 60 80

        int[] veriler = {50, 30, 20, 40, 70, 60, 80};
        for (int v : veriler) agac.ekle(v);

        System.out.println("---------- GEZİNTİ KONTROLLERİ ----------");
        
        System.out.print("InOrder   (Küçükten Büyüğe): ");
        agac.inOrder();   // Beklenen: 20 30 40 50 60 70 80

        System.out.print("PreOrder  (Kök Başta):       ");
        agac.preOrder();  // Beklenen: 50 30 20 40 70 60 80

        // İŞTE KONTROL ETMEDİĞİMİZ KISIM BURASI:
        System.out.print("PostOrder (Kök En Sonda):    ");
        agac.postOrder(); // Beklenen: 20 40 30 60 80 70 50
        
        System.out.println("------------------------------------------");
        
        // Kendi Notun: PostOrder'da 50 (ana kök) her zaman en sonda basılır!
    }

    // (Diğer yardımcı metodlar: inOrder, preOrder, sil, ekle, ara... buraya gelecek)
}