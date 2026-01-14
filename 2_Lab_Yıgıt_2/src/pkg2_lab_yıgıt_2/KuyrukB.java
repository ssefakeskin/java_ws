package pkg2_lab_yıgıt_2;

public class KuyrukB {
    Dugum bas,son;

    public KuyrukB() {
        bas=null;
        son=null;
    }
    boolean bosMu(){
        return bas==null;
    }
    void EnQueue(Dugum yeni){
        if (bosMu()) {
            bas=yeni;
            son=yeni;
        }
        else{
            son.ileri=yeni;
            son=yeni;
        }
    }
    Dugum deQueue(){
        Dugum sonuc;
        sonuc=bas;
        if (bosMu()) {
            bas=bas.ileri;
            if (bas==null) {
                son=null;
            }
        }
        return sonuc;
    }
    
    
}
