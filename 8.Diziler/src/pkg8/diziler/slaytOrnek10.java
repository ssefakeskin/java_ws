package pkg8.diziler;

import java.util.Scanner;

public class slaytOrnek10 {
    public static void main(String[] args) {
        //stringte kaç tane a harfi var?
        Scanner k=new Scanner(System.in);
        System.out.print("String gir:");
        String mesaj=k.nextLine();
        int asayi=0;
        char harf;
        for (int i = 0; i < mesaj.length(); i++) {
            harf=mesaj.charAt(i);
            if (harf=='a') {
                asayi++;
            }
            else
                continue;
        }
        
        System.out.println("a:"+asayi);
    }
    
}
