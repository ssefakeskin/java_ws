package pkg8.diziler;

import java.util.Scanner;

public class DersOrnek5 {
    public static void main(String[] args) {
        Scanner k=new Scanner(System.in);
        int paraUstu=560;
        int temp;
        int[] pUstuBanknot=new int[7];
        int[] banknotlar ={200,100,50,20,10,5,1};
        for (int i = 0; i < banknotlar.length; i++) {
            temp=paraUstu/banknotlar[i];
            pUstuBanknot[i]=temp;
            paraUstu%=banknotlar[i];//paraUstu -= temp*banknotlar[i];
            System.out.println(temp+"tane"+banknotlar[i]+"Tl'lik banknot verildi");
        }
        for (int i = 0; i <pUstuBanknot.length; i++) {
            System.out.println(pUstuBanknot[i]+" tane"+banknotlar[i]);
            
        }
        //hangi yıl için olduğuna bağlı
        //Yılın n. günü kaçıncı ayın kaçıncı gününe gelir
        //n kullanıcıdan alınacak
    }
    
}
