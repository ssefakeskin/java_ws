package pkg12.polimorfizm;
class ARABA{
    private MOTOR x=new MOTOR();//kompozisyon
    private KAPORTA k=new KAPORTA();//kompozisyon
    
    public ARABA(){
        System.out.println("her eve araba şarttır");
    }
    
    
}
class MOTOR {
    public MOTOR(){
        System.out.println("araba motorsuz calismaz");
    }
    
}
class KAPORTA{
    public KAPORTA(){
        System.out.println("araba kaportasız olmaz");  
    }
}
class SAHIN extends ARABA{
    public SAHIN(){
        System.out.println("SAHIN IYI ARABADIR");
    }
    
}
class YENI_KASA_SAHIN extends SAHIN{
    public YENI_KASA_SAHIN(){
        System.out.println("yeni kasa SAHIN hızlıdır");
    }
}
class BMW extends ARABA{
    public BMW(){
        System.out.println("bmw kalitedir");
    }
}


public class Polimorfizm_3 {
    public static void main(String[] args) {
      //  ARABA FIAT=new ARABA();
        
      // SAHIN alininarabasi=new SAHIN(); 
       //YENI_KASA_SAHIN aysenin_aranasi=new YENI_KASA_SAHIN();
       //BMW e60=new BMW();
       //ARABA x=new BMW();//SOL TARAF KALITIM ALAN SAĞ TARAF KALITIM VEREN OLACAK
       ARABA[] x=new ARABA[3]; 
       //x[0]=new ARABA();
       //x[1]=new BMW();
        for (int i = 0; i < 3; i++) {
            x[i]=new BMW();
        }
    }
    
}
