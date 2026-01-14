package ılhanaydınguı_1;

public class ogrenci {
    int no;
    String adsoyad;
    int sinif;
    char cinsiyet;

    public ogrenci(int no, String adsoyad, int sinif, char cinsiyet) {
        this.no = no;
        this.adsoyad = adsoyad;
        this.sinif = sinif;
        this.cinsiyet = cinsiyet;
    }
    public String toString(){
      return no+" "+adsoyad+" "+sinif+" "+cinsiyet;
    }
    
}
