package pkg9.metotlar;

public class soresta6 {
    public static void main(String[] args) {
    //kendisine parametre olarak gelen 10 elemanlı tamsayı dizisindeki tek olanların
    //ortalamasını geri döndüren metodu yazınız.
    int[]dizi={1,2,3,4,5,6,7,8,9,10};
        System.out.println(diziOrt(dizi));
    }
    public static double diziOrt(int[]dizi){
        int toplam=0;
        int sayac=0;
        for (int i = 0; i < dizi.length; i++) {
             if (dizi[i]%2!=0) {
                    toplam+=dizi[i];
                    sayac++;
                    
                }
        }
 
        
        
        
        
        double ort=toplam/sayac;
        return ort;
    }
}
