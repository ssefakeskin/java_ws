package pkg8.diziler;

public class toplamlarıSıfırOlanUcluler {
   //Girdi: {-1, 0, 1, 2, -1, -4}
   //Çıktı: {-1, 0, 1}, {-1, -1, 2} 
    public static void main(String[] args) {
        int[]dizi={-1, 0, 1, 2, -1, -4};
        for (int i = 0; i < dizi.length; i++) {
            for (int j = i+1; j < dizi.length; j++) {
                for (int k = j+1; k < dizi.length; k++) {
                    if (dizi[i]+dizi[j]+dizi[k]==0) {
                        System.out.println("{"+dizi[i]+","+dizi[j]+","+dizi[k]+"}");
                    }
                    else
                        continue;
                }
            }
        }
    }
    
}
