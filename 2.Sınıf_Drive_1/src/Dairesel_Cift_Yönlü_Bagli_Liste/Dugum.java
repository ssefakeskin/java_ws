package Dairesel_Cift_Yönlü_Bagli_Liste;






public class Dugum {
    String kisi;
    Dugum onceki;
    Dugum sonraki;
    public String getKisi(){
        return kisi;
    }
    public void setKisi(String kisi){
        this.kisi=kisi;
    }
    public Dugum getSonraki(){
        return sonraki;
    }
    public void setSonraki(Dugum sonraki){
        this.sonraki=sonraki;
    }
    public Dugum getOnceki(){
        return onceki;
    }
    public void setOnceki(Dugum onceki){
        this.onceki=onceki;
    }
    
}
