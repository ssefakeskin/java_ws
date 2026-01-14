package ahmetcinar2;
//iki karmaşık sayının toplamını yapan metod
class KARMASIK{
    public int reel;
    public int imajiner;//2+3i
}

public class PR40 {
    public KARMASIK x=new KARMASIK();//KOMPOZİSYON
    //MODELLEME TASARIM YAPARKEN STATİC METODLAR KULLANILMAMAYA ÇALIŞILIR DERLEYİCİ YORULUR
    //METODA PARAMETRE OLARAK CLASS GÖNDERİLEBİLİR GERİ ALıNABİLİR
    
    public static KARMASIK topla(KARMASIK a,KARMASIK  b){
        //Scanner h=new Scanner(System.in);
        KARMASIK sonuc=new KARMASIK();
        sonuc.reel=a.reel+b.reel;
        sonuc.imajiner=a.imajiner+b.imajiner;
        return sonuc;
        
    }
    public static void main(String[] args) {
        KARMASIK a=new KARMASIK();a.reel=10;a.imajiner=100;
        KARMASIK b=new KARMASIK();b.reel=30;b.imajiner=50;
        KARMASIK deger=new KARMASIK();
        deger=topla(a, b);
        System.out.println(deger.reel+" + "+deger.imajiner+"j");
        
        
    }
    
}
