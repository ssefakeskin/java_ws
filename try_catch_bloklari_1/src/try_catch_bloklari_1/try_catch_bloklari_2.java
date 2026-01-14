package try_catch_bloklari_1;

public class try_catch_bloklari_2 {
    public static void main(String[] args) {
        int a=10, b=5,c=5,sonuc;
        try{
            sonuc=a/(b-c);
            System.out.println("Sonuc: "+sonuc);
        }
        catch(ArithmeticException e){
            System.out.println("İstisna olustu.Sıfıra bölme hatası.");
        }
        finally{
            System.out.println("Finally blogu");
        }
    }
}
