package urun;

public class Icecek extends Urun{
    private String marka;
    private String tur;
    public Icecek(String isim,String birim,double fiyat,String marka,String tur){
        super(isim,birim,fiyat);//üst sınıfın özelliklerini ayarlamak için anahtar kelime
        this.marka=marka;
        this.tur=tur;
    }
   @Override//to string metodunun değiştirirken javaya haber veriri ve hata ayıklamayı sağlar
    public String toString(){
        return "ürün_adı "+isim+", id'si: "+id+","+birim+" fiyatı "+fiyat+" TL.";
    }
    
    
    public static void main(String[] args) {
        Icecek i1=Icecek("Nar Suyu","adet",4.50,"Dimes","Gazsız");
    }
    
}
