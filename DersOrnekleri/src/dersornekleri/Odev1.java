package dersornekleri;

import java.util.Scanner;


public class Odev1 {
    public static void main(String[] args) {
        //UYGULAMADA 5 TEORİDE 12 SAAT DEVAMSIZLIK HAKKIN VAR
        
        Scanner k=new Scanner(System.in);
        System.out.print("Algoritma dersinin uygulamasinda kac saat devamsizlik yaptiginizi giriniz: ");
        int udevamsizlik=k.nextInt();
        System.out.print("Algoritma dersinin teorisinde kac saat devamsizlik yaptiginizi giriniz: ");
        int tdevamsizlik=k.nextInt();
        double udevamsizlikhakki=14*2*0.2;
        double tdevamsizlikhakki=14*3*0.3;
        if (udevamsizlik<=udevamsizlikhakki && tdevamsizlik<=tdevamsizlikhakki) {
            System.out.println("GECTINIZ");

            
        }
        else
            System.out.println("KALDINIZ");
        
        
        
        
        
        
    }
    
}
