package pkg9.metotlar;

public class DersOrnek3 {
    public static void main(String[] args) {//toplamları 9 olanların indexini yazdır
        int dizi[]={2,7,11,15};
        int hedef=9;
        for (int i = 0; i < dizi.length; i++) {
            for (int j = i+1; j <dizi.length; j++) {
                if (dizi[i]+dizi[j]==hedef) {
                    System.out.println(i+" "+j);
                }
            }
            
        }
    }
    
}
