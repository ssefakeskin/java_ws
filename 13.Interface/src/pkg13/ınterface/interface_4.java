package pkg13.ınterface;
interface SINIF{
    public double PI=3.1416;
    public String isim="bilgisayar mühendisliği";
    public char x='E';
    public void yoklama();
}

interface DOKTORA extends SINIF {//SOYUT
    public void TEZ();//SOYUT
}
abstract class OGRENCI{
    public abstract void GAYRETLI();//SOYUT
    public void calisir(){//SOMUT
        System.out.println("OGRENCI calisir");
    }
}
class VELI extends OGRENCI implements DOKTORA{ //DOKTORA,SINIF DEMEYE GEREK YOK
    
    public void GAYRETLI(){
        System.out.println("GAYRETLI metodu calisti");
    }
    public void TEZ(){
        System.out.println("TEZ METODU");
    }
    public void yoklama(){
        System.out.println("YOKLAMA ");
    
}
    public VELI(){
        GAYRETLI();TEZ();yoklama();//constructor ile metodlar kullanılabilir
    }
}

public class interface_4 {//main class
    public static void main(String[] args) {
        System.out.println(SINIF.PI+" "+SINIF.isim+" "+SINIF.x);
        //SINIF.PI=1.452543;-->interface içindeki değişkenler final olduğu için değiştirilemezler
        //SINIF c=new SINIF()--->interface new olamaz sadece upcasting ile olur
        VELI c=new VELI();//constructorı çalıştırır 
    }
    
}