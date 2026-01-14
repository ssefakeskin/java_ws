public class ciftBagliListe {
    Eleman bas;
    Eleman son;

    public ciftBagliListe() {
        bas=null;
        son=null;
    }
    public void basaEkle(Eleman yeni){
        if (bas==null) {
            bas=yeni;
            son=yeni;
        }
        else{
            yeni.ileri=bas;// -->
            bas.geri=yeni;// <--
            bas=yeni;//
        }
    }
    public void sonaEkle(Eleman yeni){
        if (bas==null) {
            bas=yeni;
            son=yeni;
            
        }
        else{
            yeni.geri=son;// <--
            son.ileri=yeni;// -->
            son=yeni;
        }
    }
    public void bastanSil(){
        if (bas.ileri==null) {
           son=null; 
        }
        else{
            bas.ileri.geri=null;
            bas=bas.ileri;
        }
    }
    public void sondanSil(){
        if (bas.ileri==null) {
            bas=null;
        }
        else{
            son.geri.ileri=null;
            son=son.geri;
        }
    }
    
    public void arayaEkle(int nereye,Eleman eklenecekSayi){
        Eleman yedek=bas;
        while (yedek.sayi!=nereye) {            
            yedek=yedek.ileri;
            if (yedek==null) {
                System.out.println("Hiç eleman yok");
            }
        }
        if (yedek==son) {
            eklenecekSayi.ileri=null;
            son=eklenecekSayi;
        }
        else{
            eklenecekSayi.ileri=yedek.ileri;// --> sayıdan önceki bağ
            yedek.ileri.geri=eklenecekSayi;// <-- sayıdan sonraki bağ
        }
        eklenecekSayi.geri=yedek;// <-- sayıdan önceki bağ
        yedek.ileri=eklenecekSayi;//--< sayıdan önceki bağ
        
    }
    String listele(){
        Eleman yedek=bas;
        String liste ="";
        while (yedek!=null) {            
            liste=liste+yedek.sayi+"-->";
            
        }
        return liste;
    }
}
