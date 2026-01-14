package pkg2.pkg1_vize__hazırlık;

class Node {
    int deger;
    int yukseklik;
    Node sol;
    Node sag;

    Node(int deger) {
        this.deger = deger;
        this.yukseklik = 1; // Yeni düğüm başlangıçta 1 yüksekliğindedir [1].
    }
}

public class AVLAgaci{

    // Yardımcı metot: Düğümün yüksekliğini güvenli şekilde döndürür.
    int getYukseklik(Node n) {
        if (n == null) return 0;
        return n.yukseklik;
    }

    // Yardımcı metot: İki sayıdan büyük olanı döndürür [2].
    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // Sağ Kırılım (Sağ Çevrim) - Kaynak [3]'teki sagaKir fonksiyonu.
    Node sagaKir(Node A) {
        Node B = A.sol;
        Node T3 = B.sag;

        // Bağlantıların değiştirilmesi
        B.sag = A;
        A.sol = T3;

        // Yüksekliklerin güncellenmesi [3]
        A.yukseklik = max(getYukseklik(A.sol), getYukseklik(A.sag)) + 1;
        B.yukseklik = max(getYukseklik(B.sol), getYukseklik(B.sag)) + 1;

        return B;
    }

    // Sol Kırılım (Sol Çevrim) - Kaynak [3]'teki solaKir fonksiyonu.
    Node solaKir(Node A) {
        Node B = A.sag;
        Node T2 = B.sol;

        // Bağlantıların değiştirilmesi
        B.sol = A;
        A.sag = T2;

        // Yüksekliklerin güncellenmesi [3]
        A.yukseklik = max(getYukseklik(A.sol), getYukseklik(A.sag)) + 1;
        B.yukseklik = max(getYukseklik(B.sol), getYukseklik(B.sag)) + 1;

        return B;
    }

    // Ekleme İşlemi - Kaynak [2]'deki ekle fonksiyonu temel alınmıştır.
    Node ekle(Node temp, Node yeni) {
        // Rekürsif olarak yaprak düğüme ilerleme [1], [2]
        if (temp == null) {
            return yeni;
        } else {
            if (temp.deger > yeni.deger) {
                temp.sol = ekle(temp.sol, yeni);
            } else {
                temp.sag = ekle(temp.sag, yeni);
            }
        }

        // Yükseklik değerinin güncellenmesi [2]
        temp.yukseklik = max(getYukseklik(temp.sol), getYukseklik(temp.sag)) + 1;

        // Denge faktörünün hesaplanması [2]
        int fark = getYukseklik(temp.sol) - getYukseklik(temp.sag);

        // --- Dengesizlik Durumları ve Kırılımlar ---

        // Sol - Sol Durumu [2], [3]
        if (fark > 1 && yeni.deger < temp.sol.deger) {
            return sagaKir(temp);
        }

        // Sol - Sağ Durumu [2], [4], [5]
        if (fark > 1 && yeni.deger > temp.sol.deger) {
            temp.sol = solaKir(temp.sol);
            return sagaKir(temp);
        }

        // Sağ - Sağ Durumu [2], [3]
        if (fark < -1 && yeni.deger > temp.sag.deger) {
            return solaKir(temp);
        }

        // Sağ - Sol Durumu [2], [4]
        if (fark < -1 && yeni.deger < temp.sag.deger) {
            temp.sag = sagaKir(temp.sag);
            return solaKir(temp);
        }

        return temp;
    }

    // Ağacı yazdırmak için yardımcı metot (Preorder)
    void preorder(Node node) {
        if (node != null) {
            System.out.print(node.deger + " ");
            preorder(node.sol);
            preorder(node.sag);
        }
    }

    public static void main(String[] args) {
        AVLAgaci agac = new AVLAgaci();
        Node root = null;

        // Örnek: Kaynak [1]'deki ağaç yapısını oluşturup 19 ekleyelim.
        // Mevcut ağaç: 25, 14, 39, 7, 17
        int[] sayilar = {25, 14, 39, 7, 17, 19};

        for (int sayi : sayilar) {
            root = agac.ekle(root, new Node(sayi));
            System.out.println(sayi + " eklendi.");
        }

        System.out.print("Ağacın Preorder Dizilimi: ");
        agac.preorder(root);
    }
}