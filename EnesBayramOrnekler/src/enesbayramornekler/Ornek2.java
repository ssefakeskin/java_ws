package enesbayramornekler;

public class Ornek2 {
    public static void main(String[] args) {
        
        /*
            Bir kuruyemişci toptancıdan;
12 kilo leblebiyii kilosunu3.5 TL
25 kilo fındık,kilosunu 15.7 TL
40 kilo badem,kilosunu 22 TL den almıştır

bu ürünleri satarken,
--> leblebinin kilosunu %50 fazlası satmış
--> fındık ise,%40 fazlasına
--> badem ise,%60 fazlasına satmıştır

kuruyemişçi o günkü kazandığı para ile dükkanının kirasını ödemek istemektedir

kira tutarı:500 TL
kazandığı para 500TL den yüksek isekirayı ödeyebilsin değilse ödeyemesin...
*/
        //fiyatlar
        double leblebi=3.5;
        double fındık =15.7;
        double badem=22;
        
        double kazanılan=((12*leblebi)*1.5)+((25*fındık)*1.4)+((40*badem)*1.6);
        double maliyet= (12*leblebi) +(25*fındık)+(badem*40)  ;
        double kar= kazanılan-maliyet;
        
        if (kar>500) {
            System.out.println("Kirayi Odedin :/");
            
        }
        else{
            System.out.println("Odeyemedin");
        }
        System.out.println("Maliyet: "+maliyet);
        System.out.println("Kazanılan: "+kazanılan);
        System.out.println("Kar: " +kar);
        
        
        
    }
    
}
