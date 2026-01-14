package pkg2.pkg1_vize__hazırlık;

public class linearHash {
    int tablo[]=new int[10];
    
    
    int hashFonksiyonu(int anahtar){
        return anahtar%10;
    }
    void veriEkle(int anahtar){
        int indis=hashFonksiyonu(anahtar);
        while(tablo[indis]!=0) {
            indis=(indis+1)%10;
        }
        tablo[indis]=anahtar;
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
            while (tablo[indis]!=0){
               indis=(indis+1)%10; 
                if (anahtar==tablo[indis]) {
                    return indis;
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
        linearHash h=new linearHash();
        h.veriEkle(15);
        h.veriEkle(18);
        h.veriEkle(8);
        h.veriEkle(19);
        h.veriEkle(5);
        
        h.listele();
        System.out.println(h.ara(19));
          System.out.println("-------------------------");
          h.sil(5);
          h.listele();
          
    }
     
    
}