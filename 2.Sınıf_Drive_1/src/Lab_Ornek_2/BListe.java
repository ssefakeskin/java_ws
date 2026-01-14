package Lab_Ornek_2;
class Eleman{
    int icerik;
    Eleman ileri;

    public Eleman(int icerik) {
        this.icerik=icerik;
        ileri=null;
    }
}
public class BListe{
 Eleman bas,son;

    public BListe() {
        bas=null;
        son=null;
    }
    //Başa Ekleme
    public void basaEkle(Eleman yeni){
        if (son==null) {
            bas=yeni;son=yeni;
        }
        else{
            yeni.ileri=bas;
            bas=yeni;
        }
    }
    //Sona Ekleme
    public void sonaEkle(Eleman yeni){
        if (son==null) {
            son=yeni;
            son=yeni;
        }
        else{
            son.ileri=yeni;
                    son=yeni;
        }
    
    }
    //bastan sil
    public Eleman bastansil(){
        Eleman tmp=bas;
        if (bas!=null) {
            bas=bas.ileri;
            
        } 
        else {
            son=null;
            return null;
        }
        return tmp;
    }
    

}
        
        
        
