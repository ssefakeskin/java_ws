package pkg2.pkg1_vize__hazırlık;

class dugum{
dugum sonraki;
    int icerik;

    public dugum(int icerik) {
        this.icerik=icerik;
        sonraki=null;
        
    }
    
}

class kuyruk{
    dugum bas=null;
    dugum son=null;
   
    void ekle(int icerik){
        dugum ydugum=new dugum(icerik);
        if (bas==null) {
            bas=ydugum;
            son=ydugum;
        }
        else {
            son.sonraki=ydugum;
            son=ydugum;
            
        }
    }
    
  int cikar() {
    if (bas == null) {
        System.out.println("çıkarılacak eleman yok");
        return -1;  // veya exception fırlat
    }
    
    int deger = bas.icerik;  // Çıkarılan değeri sakla
    
    if (bas == son) {
        bas = null;
        son = null;
    }
    else {
        bas = bas.sonraki;
    }
    
    return deger;  // Değeri döndür
}
    
  
    
}




public class KuyrukListe {
    
}
