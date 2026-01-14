package pkg2_lab_yıgıt_3;

public class KuyrukC {
    Musteri [] dizi;
    int bas,son;
    int N,elemanSay=0;

    public KuyrukC(int N) {
        dizi=new Musteri[N];
        this.N=N;
        bas=0;
        son=0;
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
    void enQueue(Musteri yeni){
        if (!doluMU()) {
            dizi[son]=yeni;
            elemanSay++;
            son=(son+1)%N;
        }
    }
    Musteri deQueue(){
        Musteri sonuc;
        if (!bosMU()) {
            sonuc=dizi[bas];
            bas=(bas+1)%N;
            elemanSay--;
            return sonuc;
        }
        return null;
    }
    
    
}
