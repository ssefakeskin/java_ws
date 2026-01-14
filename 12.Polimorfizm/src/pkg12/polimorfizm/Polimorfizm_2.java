package pkg12.polimorfizm;

class BITKI{
    public BITKI(){
        System.out.println("BITKI constructor çalışıyor");
    }
public void buyur(){
    System.out.println("BITKI BUYUR");
}    
}
class CAM extends BITKI{
    public CAM(){
         System.out.println("CAM constructor çalışıyor");
    }
    public void buyur(){
    System.out.println("CAM BUYUR");
}    
    
}
class KAYIN extends BITKI{
   public KAYIN(){
         System.out.println("KAYIN constructor çalışıyor");
    } 
   public void buyur(){
    System.out.println("KAYIN BUYUR");
}    
}

public class Polimorfizm_2 {
    public static void main(String[] args) {
        
       /* BITKI ot=new BITKI();
        CAM c=new CAM();
        KAYIN k=new KAYIN();
        */
       //CAM AGAC=new CAM();//AGACIMIZ BİTKİDİR AMA KAYIN ÖZELLİĞİ TAŞIR
       //AGAC.buyur();
       /*
        BITKI x =new KAYIN();//x bitkidir ama kayındır over loadingi çözer
        x.buyur();*/
        
        BITKI [] a=new BITKI[4];
        a[0]=new CAM(); a[0].buyur();//polimorfizm var
        a[1]=new BITKI();a[1].buyur();//polimmorfizm yok
        a[2]=new KAYIN();a[2].buyur();//polimorfizm var
        a[3]=new CAM();a[3].buyur();
    }
    
}
