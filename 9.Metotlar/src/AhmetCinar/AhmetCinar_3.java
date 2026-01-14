package AhmetCinar;
//ekrana 10 defa ad yazan

public class AhmetCinar_3 {
    //kendi içinde kendinş çağırır
    //döngü olmaz
    //içinde değişken tanımlanamaz,gerekiyorsa ya global yada parametre
    //DURMA yeri olacak
    public static void yaz(int t){
        if (t<=0) System.exit(0);
        else System.out.println("Ali VELİ OSMAN");
        yaz(--t);}
        
    
    
    public static void main(String[] args) {
    yaz(10);    
    }
    
}
