package pkg13.ınterface;

//*İÇ CLASSLAR DIŞ CLASSA BAĞLI OLUP DIŞ CLASSIN DIŞINDAKİ BAŞKA CLASSLARDAN KALITIM ALABİLİR
class UNIVERSITE{
    public void universite_guzeldir(){
        System.out.println("UNIVERSITE ORTAMI GUZELDIR");
    }
}

class DIS{//DIŞ CLASS
    
    class IC_1 {//DAHILI CLASS
        public void goster_IC_1(){
            System.out.println("IC_1 classtaki metod calisti");
        }
    }
    class IC_2 extends UNIVERSITE{//ÇOKLU KALITIM
            public void yaz_IC_2(){
                System.out.println("IC_2 deki metod calisiyor");
            }
        }
}
class BOLUM extends DIS{//.IC_2 OLSAYDI KALITIM ALAMAZDI
        public BOLUM(){
            System.out.println("BOLUM constructorı calisti");
        }
        public void yaz(){
            System.out.println("BOLUM METODU CALIŞIYOR");
        }
    }

public class dahili_sınıflar_or {
    public static void main(String[] args) {
        DIS x=new DIS();
        DIS.IC_1 ali=new DIS().new IC_1();//gostere erişmek için
        ali.goster_IC_1();
        DIS.IC_2 veli=new DIS().new IC_2(); //yaz metoduna erişmek için
        veli.yaz_IC_2();
        veli.universite_guzeldir();
        BOLUM.IC_1 y=new BOLUM().new IC_1();
    }
    
}
