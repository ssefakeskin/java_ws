package pkg9.metotlar;
public class enginders1 {
    public static void main(String[] args) {
       sayiBulma();
       int toplam=topla2(2,3,4,5);
        System.out.println(toplam);
    }
    public static void sayiBulma(){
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
    
    public static int topla2(int... sayilar){//birden fazla elaman girilmesini sağlar
     int toplam=0;
        for (int sayi:sayilar) {
            toplam+=sayi;
        }
        return toplam;
    }
}
