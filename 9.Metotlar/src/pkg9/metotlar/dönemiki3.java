package pkg9.metotlar;
public class dönemiki3 {
    
    public static int Faktoriyel(int n){
        if (n<0) {
            System.out.println("Sayi negatif olamaz");
        }
        if (n==0 || n==1) {
            return 1;
        }
        return n*Faktoriyel(n-1);
        
        
    }
    
    public static void main(String[] args) {
        int sonuc=Faktoriyel(5);
        System.out.println("Faktoriyel degeri:"+sonuc);
        
        
    }
    
}
