package pkg2.pkg1_vize__hazırlık;

public class Hash {
int N;
int[] dizi;
    public Hash(int N) {
      this.N=N;
      this.dizi=new int[N];
    }
    
 int hash(int eleman){
    return eleman%N;      
 }  
 
    void ekle(int eleman){
    int indis=hash(eleman);
        while (dizi[indis]!=0) {            
            indis=(indis+1)%N;
        }
        dizi[indis]=eleman;
    }
    
    void listele(){
        for (int i = 0; i < N-1; i++) {
            System.out.print(dizi[i]+" ");
        }
    }
    
int ara(int eleman) {
    int baslangic = hash(eleman);
    int indis = baslangic;
    
    for (int i = 0; i < N; i++) {
        // Eleman bulundu
        if (dizi[indis] == eleman) {
            return indis;
        }
        
        // Boş hücre (eleman yok)
        if (dizi[indis] == 0) {
            return -1;
        }
        
        // Bir sonraki indeks (linear probing)
        indis = (indis + 1) % N;
    }
    
    return -1;  // Tüm tablo tarandı, bulunamadı
}
    
    
    void sil(int eleman){
        int indis=ara(eleman);
        if (indis!=-1 && dizi[indis]!=0) {
            dizi[indis]=-1;
        }
    }
    
    public static void main(String[] args) {
        Hash h=new Hash(10);
        h.ekle(15);
        h.ekle(15);
        h.ekle(18);
        h.ekle(8);
        h.ekle(19);
        h.ekle(5);
        
        h.listele();
        System.out.println(h.ara(19));
          System.out.println("-------------------------");
          h.sil(5);
          h.listele();
          
    }
        
    }

