package pkg2.pkg1_vize__hazırlık;

class Araba{
    String marka,lakap;
    int yılı;
    Araba sonraki;
    
    
    Araba(String marka,int yılı,String lakap){
        this.lakap=lakap;
        this.marka=marka;
        this.yılı=yılı;
        sonraki=null;
        
    }
}

public class BagliListe {
    Araba bas,son=null;
    
    void basaEkle(int gyılı,String gmarka,String glakap){
        Araba ydugum=new Araba(gmarka, gyılı, glakap);
        if (son==null) {
            bas=ydugum;
            son=ydugum;
        }
        else{
            ydugum.sonraki=bas;
            bas=ydugum;
        }
    }
    void sonaekle(int gyılı,String gmarka,String glakap){
        Araba ydugum=new Araba(gmarka, gyılı, glakap);
       if (son==null) {
            bas=ydugum;
            son=ydugum;
        }
       else{
           son.sonraki=ydugum;
           son=ydugum;
       }
    }
    
    void arayaEkle(int gyılı,String gmarka,String glakap,int sira){
        Araba ydugum=new Araba(gmarka, gyılı, glakap);
        int arabaSayisi=arabaSayisi();
        int j=1;
        Araba gecici=bas;
        if (son==null) {
            System.out.println("araya ekleyemezsin");
        }
        else if(sira<=arabaSayisi){
            while (gecici!=null) {                
            if (sira==j) {
                ydugum.sonraki=gecici.sonraki;
                gecici.sonraki=ydugum;
                break;
                
            }
            j++;
            gecici=gecici.sonraki;
              }
        }
    }
    void listele(){
        Araba gecici=bas;
        while(gecici!=null){
            System.out.print(gecici.marka+ " "+gecici.lakap+ " "+gecici.yılı+" ->");
            gecici=gecici.sonraki;
        }
    }
    
    void bastanSil(){
        if (bas==null) {
            return;
        }
        if (bas==son) {
            bas=son=null;
        }
        else bas=bas.sonraki;
    }
    
    void sondanSil(){
        Araba gecici;
        gecici=bas;
         if (bas==null) {
            return;
        }
         if (bas==son) {
            bas=son=null;
        }
         else{
        while (gecici.sonraki!=son) {
             gecici=gecici.sonraki;
        }
        gecici.sonraki=null;
        son=gecici;
         }
       
    }
    
    int arabaSayisi(){
        int tane=0;
        Araba gecici=bas;
        while (gecici!=null) {            
            tane++;
            gecici=gecici.sonraki;
        }
        
        return tane;
    }
    
    
    public static void main(String[] args) {
        BagliListe a=new BagliListe();
        a.basaEkle(2018,  "merso", "sahin");
        a.sonaekle(2010, "tofas", "domaltan");
        a.arayaEkle(2014, "fiat", "doblo", 1);
        a.sonaekle(2012, "subaru", "rx");
        a.listele();
        
        System.out.println("--------------------");
        a.sondanSil();
        a.bastanSil();
        a.listele();
        
        
    }
    
}

