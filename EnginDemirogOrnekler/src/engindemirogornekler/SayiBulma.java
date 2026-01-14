package engindemirogornekler;
public class SayiBulma {
    public static void main(String[] args) {
      int[] sayilar=new int[]{1,2,5,7,9,10};
      int aranacak=5;
      boolean varMi=false;
        for (int sayi:sayilar) {
            if (sayi==aranacak) {
                varMi=true;
                break;
            }
        }
        if (varMi) {
            System.out.println("Mevcut");
        }
        else
            System.out.println("Degil");
        
        
        
    }
}
