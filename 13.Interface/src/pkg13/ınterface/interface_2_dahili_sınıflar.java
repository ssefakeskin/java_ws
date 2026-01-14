package pkg13.ınterface;
//dahili üye sınıflar başka sınıflardan türetilebilir
        //çoklu kalıtımı destekler
        
        //YEREL SINIFLAR
        /*
        1-yapılandırıcıların içinde
        2-classların içinde
        3-metotlar içinde
        4-statik alanlara toplu değer vermek için 
        5-stattik olmayab alanlara toplu değer veren bloğun içinde kullanılabilir
        
        *tanımlandıkları metod ve bloğun dıdşından erişilemezler
        
        *başka sınıflardan türetilebilir veya arayüzlere erişebilir
        
        *yerel sınıfların constructor ı olabilir
        
        *içinde bulundukları metodun sadece final olan değişkene ulaşabilir
        
        *static olarak tanımlanamaz
        
        *private,protected,public,friendly sahip olabilirler
        
        *isimsiz sınıflar türetilemez ve erişilemez
        
        *isimsiz sınıfların constructor ı olmaz
        
        *çoklu kalıtımı tamamen destekler
        */
        
interface SINIF{
    public void yoklama();
}
class BD1 implements SINIF{
    public void yoklama(){
        System.out.println("BD1 yoklama metodu çalışıyor");
}
}
        





public class interface_2_dahili_sınıflar {//main class
    public static void main(String[] args) {
        BD1 ilksınıf=new BD1();
        ilksınıf.yoklama();
       // SINIF ikinci=new SINIF(); soyut olduğu için olmaz
       SINIF ikinci =new BD1();
       ikinci.yoklama();
        
        
    }
}
