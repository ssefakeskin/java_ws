package ahmetcinar2;

class ali{
    public void yaz(){//static kullanılmaz çünkü metot içinden erişim sağlanıyor
        //MÜMKÜN OLDUĞU KADAR STATİC KULLANILMAMAYA ÇALIŞILIR ÇÜNKÜ DİNAMİK PROGRAMLAMA İÇİN
        System.out.println("ali classı içindeyiz"); 
    }
}

class veli{
    public void topla(int a,int b){
        System.out.println("sayıların toplam: "+(a+b)+" dir");
    }
}

public class PR10 {//MAİN CLASS
    ali a=new ali();//KOMPOZİSYONDUR
    veli v=new veli();
    public void ekran(){
        System.out.println("ana classraki ekran metodu içindeyiz");
    }
    public static void main(String[] args) {
        PR10 pp=new PR10();
        pp.v.topla(10, 100);
        pp.ekran();
        pp.a.yaz();
        
        
        
    }
    
}
