package pkg8.diziler;

public class slaytOrnek7 {
    public static void main(String[] args) {
      int dizi[]=new int[300];
      int toplam=0,kalan=0;
      
        for (int i = 0; i < 300; i++) {
            dizi[i]=i+1;
        }
        for (int i = 0; i < 300; i++) {
            while (i==0) {                
              kalan= i%10;
              toplam+=kalan;
              i/=10;
            }
            if (i/toplam==0) {
                System.out.println(i);
            }
        }
    }
    
}
