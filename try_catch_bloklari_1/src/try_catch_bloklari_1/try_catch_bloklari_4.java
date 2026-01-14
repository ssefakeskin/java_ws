package try_catch_bloklari_1;

import java.util.Scanner;

public class try_catch_bloklari_4 {
    public static void main(String[] args) {
        int[] sayilar={10,6,9,14,3};
        Scanner input=new Scanner(System.in);
        try{
            System.out.println("Erismek istediginiz indeks numarasını giriniz");
            int index=input.nextInt();
            System.out.println("Secilen Eleman: "+sayilar[index]);
        }
        catch(ArrayIndexOutOfBoundsException e ){
            System.out.println("hata: Gecersiz indeks"+e.getMessage());
        }
        catch(Exception e){
            System.out.println("Bilinmeyen bir hata oluştu");
        }
        
        finally{
            System.out.println("Program sona erdi");
        }
    }
    
}
