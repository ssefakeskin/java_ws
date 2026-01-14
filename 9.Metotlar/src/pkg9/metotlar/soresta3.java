package pkg9.metotlar;

public class soresta3 {
    public static void main(String[] args) {
    //kendisine parametre olarak gelen pozitif tamsayının faktöyelini geri döndüren methodu yazınız.
        faktoriyel(5);
    
    }
    
    public static void faktoriyel(int sayi){
        int carpim=1;
        for (int i = 1; i <= sayi; i++) {
            carpim*=i;
        }
        System.out.println("Sonuc: "+carpim);
    }
    
}
