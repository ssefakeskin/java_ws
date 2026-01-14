package pkg8.diziler;

import java.util.Scanner;

public class leetCodeOrnek2 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Dizi Boyut: ");
        int diziBoyut=sc.nextInt();
        int dizi[]=new int[diziBoyut];
        int sayi;
        for (int i = 0; i < diziBoyut; i++) {
            System.out.println((i+1)+".Elaman: ");
            dizi[i]=sc.nextInt();
        }
        for (int i = 0; i < diziBoyut; i++) {
         sayi+=(int)(Math.pow(10, diziBoyut));
         diziBoyut--;
        }
       
        
        
        
    }
    
}
