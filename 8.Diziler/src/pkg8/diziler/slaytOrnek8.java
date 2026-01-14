package pkg8.diziler;

import java.util.Scanner;

public class slaytOrnek8 {
    public static void main(String[] args) {
        Scanner k =new Scanner(System.in);
        System.out.println("n degeri(n>=1):");
        int n =k.nextInt();
        int bas =20;
        for (int i = 0; i < n; i++) {
            bas/=2;
        }
                System.out.println(bas);
    }
    
}
