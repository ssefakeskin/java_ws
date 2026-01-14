 package pkg9.metotlar;

public class enesders1 {
    public static void main(String[] args) {
        //bir kod bloğunu birden çok kez çağırmak için metodlar kullanılır
        //temiz kodun temeli metodlardır
        //parametresiz ve geriye değer döndürmeyen metot tanımlama
        //parametreli ve geriye değer döndürmeyen metot tanımlama
        //parametreli ve geriye değer döndüren metot tanımı -return
        isimYazdir();
        topla(17, 5);//metotların değişkenlerine parametre denir
        isimSoyİsimYazdır("Sefa", "Keskin");
        int metoddanGelenSonuc=carp(3, 5);//returnden gelen sonuc değişkeninin değerini istenilen değişkene atar
        String donenDeger=isimDondur("Sefa");
    }
    /*
    erişim_belirleyicisi dönüş_tipi adi()
    Metotlar size hizmet eden kod bloklarıdır.Bir kere yazar heryerde kullanabilirsiniz.
    */
    public static void isimYazdir(){
        System.out.println("Gunes");//bir kez yaz istediğin yerde çağır ve kullan
    }
    
    public static void topla(int sayi1,int sayi2){//parametrenin veritipi_parametrenin adı
       int sonuc=sayi1+sayi2; 
        System.out.println("Sonuç: "+sonuc);
    }
    public static void isimSoyİsimYazdır(String isim,String soyisim){
        System.out.println("İsim ve Soyisim: "+isim+" "+soyisim);
    }
    public static int carp(int sayi1,int sayi2){//döndüreceğin değer staticin yanındaki veritipinde olamlıdır
        int sonuc=sayi1*sayi2;//bu metodun sonucu int tipinde dönmeli
        System.out.println(sonuc);
        return sonuc;//return metodun çağırıldığı yere döner
    }
    public static String isimDondur(String isim){//void geriye değer döndürmeyenbir metottur String yerine void olursa hata verir
        return isim;
        //int a=5; yazılırsa bu koda ulaşılamaz returnle metoddan çıktığı için hata verir
    }
    //return;
    //1-bir değeri döndürmek için kullanılır
    //2-bir metodu sonlandırmak için kullanılır
    
}
