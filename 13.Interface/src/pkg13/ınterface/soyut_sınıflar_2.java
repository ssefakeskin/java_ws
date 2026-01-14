package pkg13.ınterface;
abstract class A1{
    public abstract void ciz();
}
abstract class B1 extends A1{
    public abstract void yap();
}
class C1 extends B1{
    public void ciz(){
        System.out.println("CİZ metodu C1 icinde somutlastı");
}
    public void yap(){
        System.out.println("YAP metodu C1 icinde somutlaştı");
    }
}
class D1 extends C1{
    public void SON(){
        System.out.println("D1 icindeki SON metodu calisir");
    }
}
//soyut somuta ve soyuta kalıtım verebilir
public class soyut_sınıflar_2 {
    public static void main(String[] args) {
        D1 ali =new D1();
        C1 veli =new D1();
       // C1 osman =new B1(); HATA
        A1 fatma= new D1();//DOĞRU
        //hiyerarşi önemli
       // A1 fatma=new A1();SOYUT SINIFLAR TÜRETİLEMEZ
       
    }
    
}
