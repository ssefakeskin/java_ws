package dersornekleri;

import java.util.Scanner;

public class DersOrnekleri9 {
    public static void main(String[] args) {
       char a='*';
        Scanner k =new Scanner(System.in);
        int n =k.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(a);
                
            }
            System.out.println(a);
        }
    }
    
}
