package pkg2.pkg1_vize__hazırlık;

class Kuyruk{
    int kuyrukDizi[];    // Elemanları tutan dizi
    int N;               // Dizinin boyutu
    int bas;             // İlk elemanın indeksi
    int son;             // Son elemanın indeksi
    int elemanSayisi;    // Kuyruktaki eleman sayısı

    public Kuyruk(int N) {
        this.N=N;
        kuyrukDizi=new int[N];
         bas = 0;           // Başlangıçta baş 0'da
         son = -1;          // Henüz eleman yok, son -1
         elemanSayisi = 0;  // Boş kuyruk
    }
    
   void ekle(int j) {
    if (son == N-1) son = -1;  // Son indeks dizi sonundaysa başa dön (dairesel!)
    kuyrukDizi[++son] = j;      // son'u bir artır, sonra ekle
    elemanSayisi++;             // Eleman sayısını artır
}
    int cikar() {
    int temp = kuyrukDizi[bas++];  // bas indeksindeki elemanı al, sonra bas'ı artır
    if (bas == N) bas = 0;          // Baş dizi sonuna geldiyse başa dön (dairesel!)
    elemanSayisi--;                 // Eleman sayısını azalt
    return temp;
}
    
}

public class KuyrukDizi {
    public static void main(String[] args) {
        Kuyruk k=new Kuyruk(25);
        k.ekle(1);
        k.ekle(2);
        System.out.println(k.cikar()); k.ekle(3);
        for (int i = 4; i < 10; ++i) {
            k.ekle(i);
        }
        while (k.elemanSayisi!=0) {            
            System.out.println(k.cikar());
        }
    }
    
}
