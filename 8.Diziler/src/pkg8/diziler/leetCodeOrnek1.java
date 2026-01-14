package pkg8.diziler;

import java.util.Scanner;

public class leetCodeOrnek1 {
    public static void main(String[] args) {
      //{2,2,1}
      //{1}
      //tekrar etmeyenleri yazdır
        Scanner sc =new Scanner(System.in);
        System.out.println("Kac boyutlu olsun: ");
        int diziBoyut=sc.nextInt();
        int[] dizi=new int[diziBoyut];
        for (int i = 0; i < diziBoyut; i++) {
            System.out.println((i+1)+".Elamanı gir");
            dizi[i]=sc.nextInt();
        }
        for (int i = 0; i < diziBoyut; i++) {
            for (int j = 1; j < diziBoyut; j++) {
                if (dizi[i]==dizi[j]) {
                     break;
                    
                }
                else
                    System.out.println(dizi[i]);
                   
            }
        }
        
        
    }
    
}
