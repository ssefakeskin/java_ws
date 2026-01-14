package engindemirogornekler;

public class asalsayibulma {
    public static void main(String[] args) {
       int number=15;
       boolean asalMi=false;
        for (int i = 2; i < number; i++) {
            if (number%i==0) {
                asalMi=false;
                break;
            }
            else
            asalMi=true;
        }
        if (asalMi==true) {
            System.out.println("Sayi asal");
        }
        else
            System.out.println("Degil");
    }
    
}
