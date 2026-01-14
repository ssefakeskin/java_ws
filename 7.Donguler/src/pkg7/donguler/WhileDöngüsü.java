package pkg7.donguler;

import java.util.Scanner;

public class WhileDöngüsü {
    public static void main(String[] args) {
        Scanner k=new Scanner(System.in);
      //while döngüsünde değişken dışarda tanımlanır
      //arttırma işlemide while döngüsü içinde kullanılır
      //for un parçalı hali gibidir ama if koşuluna benzer
      
      //1den 10 a kadar yazdır
      
      /*int i=1;
        while (i<=10) {  
            
            System.out.println(i);
            
            i++;
        }
        */
      
      
        //1den 10 a kadarki çift sayiları yazdırma
        
        int i=0;
        while (i<=10) {  
            if (i%2==0) {
                System.out.println(i);
            }
             i++;
        }
        
            
        
    }
    
}
