package pkg9.metotlar;
public class soresta2 {
    public static void main(String[] args) {
    //kendisine parametre olarak gelen pozitif tamsayının kaç basamaklı olduğunu geri döndüren method yazınız. 
        
        System.out.println(basamakSayısı(12345));
        
    }
    public static int basamakSayısı(int sayi){
        int sayac=0;
        while (sayi>0) {            
         sayi /=10;
         sayac++;
        }
        
        
        
        
        
        return sayac;
    }
}
