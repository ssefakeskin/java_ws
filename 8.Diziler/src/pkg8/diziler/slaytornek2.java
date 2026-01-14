package pkg8.diziler;

import java.util.Scanner;

public class slaytornek2 {
    public static void main(String[] args) {
        Scanner k =new Scanner(System.in);
        System.out.println("Dizinin buyuklugunu giriniz: ");
        int diziUzun=k.nextInt();
        int dizi1[]=new int[diziUzun];
        int dizi2[]=new int[diziUzun];
        int dizi3[]=new int[diziUzun];
        System.out.println(diziUzun+" Tane Tamsayı Giriniz:");
        for (int eleman1:dizi1) {
            dizi1[eleman1]=k.nextInt();
        }
         System.out.println(diziUzun+" Tane Tamsayı Giriniz:");
        for (int eleman2:dizi2) {
            dizi2[eleman2]=k.nextInt();
        }
        System.out.println("Bir operatör girin(+,-,*):");
        String operator=k.nextLine();
        switch (operator) {
            case "+":
                for (int i = 0; i < diziUzun; i++) {
                    dizi3[i]=dizi1[i]+dizi2[i];
                }
                break;
                case "-":
                for (int i = 0; i < diziUzun; i++) {
                    dizi3[i]=dizi1[i]-dizi2[i];
                }
                break;
                case "*":
                for (int i = 0; i < diziUzun; i++) {
                    dizi3[i]=dizi1[i]*dizi2[i];
                }
                break;
        }
        for (int i = 0; i < diziUzun; i++) {
            System.out.print(" "+dizi3[i]);
        }
    }
 
   
    
            
    
}
