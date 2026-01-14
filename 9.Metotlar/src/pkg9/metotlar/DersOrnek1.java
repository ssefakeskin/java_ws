package pkg9.metotlar;

public class DersOrnek1 {
    public static void main(String[] args) {
     int[] a={2,4,12,2,1,16};
     int[] sonuc=maxMinBul(a);
        System.out.println(sonuc[0]+" "+sonuc[1]);
             
    }
     public static int maxMinBul(int dizi[]){
         int max=dizi[0];
         int min=dizi[0];
         for (int i = 0; i < dizi.length; i++) {
             if (dizi[i]>max) 
                 max=dizi[i];
             if (dizi[i]<min) 
                 min= dizi[i];
         }
         int sonuc[]={min,max};
         return sonuc;
         
     }
        
        
        
    /*    int buyuk=buyukBul(3, 5);
        System.out.println(buyuk);
    }
    public static int buyukBul(int a,int b){
        int buyuk;
        if (a>b) {
            buyuk=a;
        }
        else
            buyuk=b;
        return buyuk;
    }
    */
    /*    aralıktakiAsallariYazdir(100, 200);
        System.out.println("");
        aralıktakiAsallariYazdir(300, 500);
    }
 public static void aralıktakiAsallariYazdir(int ilk,int son){
            for (int sayi = ilk; sayi <= son; sayi++) {
                if (asalBul(sayi)) {
                    System.out.println(sayi);
                }
            }
    
       
}
    
    public static boolean asalBul(int sayi){
    boolean asalMi=true;
        for (int j = 2; j < sayi; j++) {
            if (sayi%j==0) 
                asalMi=false;
        }
        return asalMi;
        }
      */  
    
    
    
    
    
    
    
}
}

