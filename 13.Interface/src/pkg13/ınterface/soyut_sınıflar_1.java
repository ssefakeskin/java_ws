package pkg13.ınterface;

abstract class SINIF{
    public abstract void goster();//soyut metodda parantez grubu yok
    public void yaz(){
        System.out.println("ekrana yazma işlemi SINIF classında");
    }
}
class BIRINCI extends SINIF{
    @Override
    public void goster(){
            System.out.println("BIRINCI içindeki goster metodu");
}
    
}

public class soyut_sınıflar_1 {

    public static void main(String[] args) {
    // *soyut sınıflar içinde en az bir tane gövdesiz yordam bulunur 
    // *soyut sınıflar new() ile oluşturulamaz
    // ÖR: abstract void calis(); : gövdesi olmayan soyut yordam
    // gövdesi ilk somutlaştığı classın içinde bulunmalıdır
    //uml diyagramında kesikli çizgi ile çizilir
    //uml diyagramında + publici gösterir
    // *eğer bir işlem değişik verilerle aynı işi yapıyorsa bu işlem soyut
    //sınıflar içerisinde tanımlanır
    
    //SINIF BD1=new SINIF(); -->HATA çünkü soyut classla new türetilemez
    SINIF BD1=new BIRINCI();//:upcasting sol soyut sağ somut
    BD1.goster();
    BD1.yaz();
    
    BIRINCI BD2=new BIRINCI();
    BD2.yaz();BD2.goster();
    
        
        
        
    }
    
}
