package pkg13.ınterface;
interface SINIF{
    public void yoklama();
}

interface DOKTORA {//SOYUT
    public void TEZ();//SOYUT
}
class OGRENCI{
    public void calisir(){
        System.out.println("OGRENCI calisir");
    }
}
class AYSE extends OGRENCI implements SINIF,DOKTORA{
    public void yoklama(){
            System.out.println("yoklama al metodu");
}
    public void TEZ(){
        System.out.println("doktora öğrencisi TEZ hazırladı");
    }
}


public class interface_3 {//main class
    public static void main(String[] args) {
        AYSE y=new AYSE();
        y.TEZ();y.calisir();y.yoklama();
    }
    
}
