package AhmetCinar1;
//bir classı başka bir classa constructor üzerinden parametre olarak gönderme

class AA{
    public static void goster(){
        System.out.println("GOSTER METODU");
    }
}
public class Classlar3 {//ANA class
    public Classlar3(AA x){//PARAMETRESİ CLASS
        x.goster();
    }
    public static void main(String[] args) {
        AA x1 =new AA();
        Classlar3 y=new Classlar3(x1);
    }
    
}
