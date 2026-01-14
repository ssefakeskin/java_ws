package try_catch_bloklari_1;

import java.util.Scanner;

public class try_catch_bloklari_3 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        try{
            int n =Integer.parseInt(input.nextLine());
            if (99%n==0) {
                System.out.println(n+" 99 un bir faktorüdür");
            }
        }
        catch(ArithmeticException e){
            System.out.println("Aritmetik istisna 0 girildi."+e);
        }
        catch(NumberFormatException e){
            System.out.println("Sayi girisi problemi .tüm sayi girilmedi");
        }
        
        
    }
    
}
