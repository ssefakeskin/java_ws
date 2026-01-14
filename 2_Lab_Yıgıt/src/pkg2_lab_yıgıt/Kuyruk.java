package pkg2_lab_yıgıt;

public class Kuyruk {
    Ogrenci[] dizi;
    int bas,son;
    int N;

    public Kuyruk(int N) {
        dizi=new Ogrenci[N];
        this.N=N;
        son=0;
        bas=0;
    }
    boolean bosMU(){
        if (bas==son) {
            return true;
        }
        else
            return false;
    }
    boolean doluMU(){
        if (bas==(son+1)%N) {
            return true;
        }
        else
            return false;
    }
    void enQueue(Ogrenci yeni){
        if (!doluMU()) {
            dizi[son]=yeni;
            son=(son+1)%N;
        }
    }
    Ogrenci deQueue(){
        Ogrenci sonuc;
        if (!bosMU()) {
            sonuc=dizi[bas];
            bas=(bas+1)%N;
            return sonuc;
        }
        return null;
    }
    
}
