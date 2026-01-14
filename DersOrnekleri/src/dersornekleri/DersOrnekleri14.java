package dersornekleri;

public class DersOrnekleri14 {
    public static void main(String[] args) {
        int terim=2,n=3;
        double toplam=2;
        
        for (int i = 0; i < n-1; i++) {
            if (i%2==0) 
                terim+=2;
            else
                terim+=3;
            
            toplam+=terim;
        }
        System.out.println(toplam/n);
    }
    
    
}
