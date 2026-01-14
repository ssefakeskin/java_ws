package pkg2.pkg1_vize__hazırlık;

//SADECE VERİLERİN BULUNMASI VE ARAMA KISMINDA Bİ DEĞİŞİKLİK OLUR
//indis+i*i


public class quadraticHash {
    int tablo[]=new int[10];
    
    
    int hashFonksiyonu(int anahtar){
        return anahtar%10;
    }
    void veriEkle(int anahtar){
        int indis=hashFonksiyonu(anahtar);
        int yeniIndis=indis;
        int artis=0;
        while(tablo[yeniIndis] != 0) {
            yeniIndis=(indis +artis*artis)%10;
            artis++;
        }
        tablo[yeniIndis]=anahtar;
    }
    
    void listele(){
        for (int i = 0; i < 10; i++) {
            System.out.print(tablo[i]+" ");
        }
    }
    
    int ara(int anahtar){
        int indis=hashFonksiyonu(anahtar);
        if (anahtar==tablo[indis]) {
            return indis;
        }
        else{
            int yeniIndis=indis;
            int artis=1;
            while (tablo[indis]!=0){
               yeniIndis=(indis+artis*artis)%10; 
               artis++;
                if (anahtar==tablo[yeniIndis]) {
                    return yeniIndis;
                }
            }
        }
        return -1;
    }
    
    void sil(int anahtar){
        int indis=ara(anahtar);
        if (indis!=-1 && tablo[indis]!=0) {
            tablo[indis]=-1;
    
}
    }
    
     public static void main(String[] args) {
        quadraticHash h=new quadraticHash();
        h.veriEkle(15);
        h.veriEkle(18);
        h.veriEkle(8);
        h.veriEkle(19);
        h.veriEkle(5);
        
        h.listele();
        System.out.println("-------->"+h.ara(19));
          System.out.println("-------------------------");
          h.sil(5);
          h.listele();
          
    }
}
