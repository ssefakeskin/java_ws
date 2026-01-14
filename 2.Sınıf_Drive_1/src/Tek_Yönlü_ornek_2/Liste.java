package Tek_Yönlü_ornek_2;

public class Liste {
    Ogrenci ilk,son=null;
    
    public void basaEkle(int no,String ad,String soyad,int vize,int genel){
        Ogrenci ogr=new Ogrenci(no, ad, soyad, vize, genel);
        if (son==null) {
            ilk=ogr;
            son=ogr;
        }
        else{
            ogr.sonraki=ilk;
            ilk=ogr;
        }
    }
    public void sonaEkle(int no,String ad,String soyad,int vize,int genel){
        Ogrenci ogr=new Ogrenci(no, ad, soyad, vize, genel);
        if (ilk==null) {
            ilk=ogr;
            son=ogr;
        }
        else{
            son.sonraki=ogr;
            son=ogr;
        }
    }
    public void arayaEkle(int no,String ad,String soyad,int vize,int genel,int sira){
        Ogrenci ogr=new Ogrenci(no, ad, soyad, vize, genel);
        int ogr_sayisi=ogrenciSayisi();
        int j=1;
        Ogrenci gecici=ilk;
        if (sira<=ogr_sayisi) {
            while (gecici!=null) {                
                if (j==sira) {
                    ogr.sonraki=gecici.sonraki;
                    gecici.sonraki=ogr;
                }
                gecici=gecici.sonraki;
                j++;
            }
        }
        else{
            System.out.println("araya ekleme yapılamıyor");
        }
    }
    
    public void listele(){
        Ogrenci gecici=ilk;
        while (gecici!=null) {            
            System.out.println("Ogrenci No: "+gecici.no+" Adı: "+gecici.ad+" Soyadı: "+gecici.soyad+" Vize: "+gecici.vize+" Genenl: "+gecici.genel);
            gecici=gecici.sonraki;
        }
    }
    
    public void bastanSil(){
        ilk=ilk.sonraki;
        if (ilk==null) {
            son=null;
        }
    }
    public void sondanSil(){
        Ogrenci gecici,once;
        gecici=ilk;
        once=null;
        while (gecici!=son) {            
            once=gecici;
            gecici=gecici.sonraki;
        }
        if (once==null) {
         ilk=null;
         son=null;
        }
        else{
           once.sonraki=null;
           son=once;
        }
    }
    
    public void numaradanSil(int no){
        Ogrenci gecici,once;
        gecici=ilk;
        once=null;
        while (gecici.no!=no) {            
            once=gecici;
            gecici=gecici.sonraki;
        }
        once.sonraki=gecici.sonraki;
    }
    
    public void ogrenciBilgileri(int no){
        Ogrenci gecici=ilk;
        while (gecici!=null) {            
            if (gecici.no==no) {
                System.out.println("Ogrenci No: "+gecici.no+" Adı: "+gecici.ad+" Soyadı: "+gecici.soyad+" Vize: "+gecici.vize+" Genenl: "+gecici.genel);
                break;
            }
            else{
                gecici=gecici.sonraki;
            }
        }
    }
    
    public void tekCift(){
        Liste Tek=new Liste();
        Liste Cift=new Liste();
        Ogrenci gecici=ilk;
        while (gecici!=null) {            
            if (gecici.no%2!=0) {
             Tek.sonaEkle(gecici.no, gecici.ad, gecici.soyad, gecici.vize, gecici.genel);
            }
            else{
                 Cift.sonaEkle(gecici.no, gecici.ad, gecici.soyad, gecici.vize, gecici.genel);
                
            }
            gecici=gecici.sonraki;
        }
        System.out.println("Tek numaralı öğrencilerin listesi:");
        Tek.listele();
        System.out.println("Cift numaralı öğrencilerin listesi:");
        Cift.listele();
    }
    
    public void ortalamaBul(){
        double ort=0;
        Ogrenci gecici=ilk;
        while (gecici!=null) {            
            ort=gecici.vize*0.4+gecici.genel*0.6;
            System.out.println("Ogrenci No: "+gecici.no+"Ortalama Notu: "+ort);
            gecici=gecici.sonraki;
        }
    }
    
    public void dusukGenel(){
        int not=ilk.genel;
        Ogrenci gecici=ilk;
        Ogrenci tmp=null;
        while (gecici!=null) {            
            if (gecici.genel<not) {
                not=gecici.genel;
                tmp=gecici;
            }
            gecici=gecici.sonraki;
        }
        System.out.println("En düşük genel sınav notuna sahip ogrenci:");
        System.out.println("Ogrenci no: "+tmp.no+" Adı: "+gecici.ad+" Soyadı: "+tmp.soyad+" Genel: "+tmp.genel);
    }
    
    
    public int ogrenciSayisi(){
        int ogrenci_sayisi=0;
        Ogrenci gecici=ilk;
        while (gecici!=null) {            
            gecici=gecici.sonraki;
            ogrenci_sayisi++;
        }
        return ogrenci_sayisi;
    }
    
}
class Ogrenci{
    int no;
    String ad;
    String soyad;
    int vize;
    int genel;
    Ogrenci sonraki;

    public Ogrenci(int no, String ad, String soyad, int vize, int genel) {
        this.no = no;
        this.ad = ad;
        this.soyad = soyad;
        this.vize = vize;
        this.genel = genel;
       sonraki=null;
    }
    
}