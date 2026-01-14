package Lab_Ornek_1;
public class Dizi{
    int boyut;
    String[] elemanlar;
    int indis;
    
    public Dizi(int boyut){
        this.boyut=boyut;
        this.elemanlar=new String[boyut];
        this.indis=0;
}
    
    public void ekle(String kelime){
        if (this.indis<this.boyut) {
            this.elemanlar[this.indis]=kelime;
            this.indis=0;
        }
        else{
            System.out.println("Dizi dolu");
        }
    }
    public void sil(String kelime){
    }


    
}
