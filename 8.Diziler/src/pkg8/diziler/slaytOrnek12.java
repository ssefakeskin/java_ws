package pkg8.diziler;

import java.util.Scanner;

public class slaytOrnek12 {
    public static void main(String[] args) {
        Scanner k =new Scanner(System.in);
        String mesaj=k.nextLine();
        String yeniMesaj=mesaj.replace("e", "a");
        System.out.println(mesaj);
        System.out.println(yeniMesaj);
    }
    
}
