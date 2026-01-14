package ahmetcinar2;
//class lar metodlara parametre olraka gecilebilir???!!!

class AA{
public int t=100;
public String s="YAZOKULU";
}

public class PR30 {
    public static void ONEMLI(AA x){
        System.out.println(x.t);
        System.out.println(x.s);
    }
    
    public static void main(String[] args) {
        AA deger=new AA();
        ONEMLI(deger);
    }
    
}
