package pkg9.metotlar;

public class dönemiki2 {
    
    public static void isimYaz(String isim,int tekrar){
        
        if (tekrar==0) {
            return;
        }
            System.out.println(isim);
        isimYaz(isim, tekrar-1);
        
    }
    
    
    
    
    
    
    
    public static void main(String[] args) {
    
        isimYaz("Emre", 5);
        
        
    }
    
}
