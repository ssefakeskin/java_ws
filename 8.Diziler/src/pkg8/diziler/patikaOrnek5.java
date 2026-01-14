package pkg8.diziler;

import java.util.Scanner;
import java.util.Arrays;

public class patikaOrnek5 {
    public static void main(String[] args) {
        Scanner k =new Scanner(System.in);
        System.out.println("Dizi boyutu n :");
        int diziUzun=k.nextInt();
        int []dizi=new int[diziUzun];
        int[] diziSonuc=new int[diziUzun];
        for (int i = 0; i < diziUzun; i++) {
            System.out.println((i+1)+".Elamanı :");
            dizi[i]=k.nextInt();
        }
        System.out.println("Sıralama:"+ Arrays.sort(dizi));
        
        
    }
    
}
