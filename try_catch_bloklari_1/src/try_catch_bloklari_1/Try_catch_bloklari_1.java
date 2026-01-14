package try_catch_bloklari_1;

import java.util.Scanner;

public class Try_catch_bloklari_1 {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        boolean isValid=false;
        int num= 0;
        while (!isValid) {            
            isValid=true;
            try {
                System.out.println("Tam sayı gir: ");   
                num =input.nextInt();
                System.out.println("Girilen sayı: "+num);
            }
            catch(Exception e){
                input.nextLine();
                isValid=false;
                System.out.println("Tam sayi degil");
            }
        }
        
        
        
        
        
        
    }
    
}
