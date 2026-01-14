package ahmetcinar2;

class SINIF{
    private int t=100;
    public String s="Yaz okulu";
    public void yaz(){
        goster();//private olan metoda başka metoddan ulaşmak için public bir metodda kullaılmalıdır
        System.out.println("yaz metodu içindeyiz");
        System.out.println("t degeri:"+t+"'dir");//private değişkne eulaşmak için public metod kullanılır
    }
    private void goster(){
        System.out.println("gostermetodu çalışıyor"); 
    }
}

public class PR20 {
    public static void main(String[] args) {
        SINIF a1=new SINIF();
        //a1.goster(); private olduğu için erişilimez
        a1.yaz();
        System.out.println(a1.s);
        //System.out.println(a1.t); private olduğu için erişilemez
        
    }
            
    
}
