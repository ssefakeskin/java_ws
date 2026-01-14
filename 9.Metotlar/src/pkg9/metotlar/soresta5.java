package pkg9.metotlar;

public class soresta5 {
    public static void main(String[] args) {
    //kendisine parametre olarak gelen tamsayı dizisindeki en büyük ikinci sayıyı
    //geri döndüren methodu yazınız.
    //1,2,3
    int[]dizi={1,3,6,4,7,2};
        System.out.println(enBuyukIkinci(dizi));
    }
    public static int enBuyukIkinci(int[]dizi){
        int ikinci=dizi[1];
        int max=dizi[0];
        int temp;
        for (int i = 0; i < dizi.length; i++) {
            if (dizi[i]>max) {
                max=dizi[i];
            }
            
        }
        for (int i = 0; i < dizi.length; i++) {
            if (dizi[i]<max && dizi[i]>ikinci) {
                ikinci=dizi[i];
            }
        }
        
        
        
        return ikinci;
    }
}
