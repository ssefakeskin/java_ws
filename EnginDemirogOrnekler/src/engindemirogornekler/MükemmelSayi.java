package engindemirogornekler;

public class MükemmelSayi {
    public static void main(String[] args) {
        //6--->1+2+3
        int number=6;
        int toplam=0;
        for (int i = 1; i < number; i++) {
            if (number%i==0) {
         toplam+=i;       
            }
        }
        if (toplam==number) {
            System.out.println("Mukemmel sayi");
        }
        else
            System.out.println("Mukemmel Sayi Degil");
        
        
    }
    
}
