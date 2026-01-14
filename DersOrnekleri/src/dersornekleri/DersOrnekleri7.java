package dersornekleri;

import java.util.*;

public class DersOrnekleri7 {
    public static void main(String[] args) {
        Scanner k = new Scanner(System.in);
        System.out.print("Kelimeyi Giriniz: ");
        String kelime = k.nextLine();
        int kelimeuzunluk = kelime.length();
        boolean a = true;

        for (int i = 0; i < kelimeuzunluk / 2; i++) {
            char harf1 = kelime.charAt(i);
            char harf2 = kelime.charAt(kelimeuzunluk - i - 1);

            if (harf1 != harf2) {
                a = false; 
                break; 
            }
        }

        if (a) {
            System.out.println("Kelimeniz Palindromdur");
        } else {
            System.out.println("Kelimeniz Palindrom Degildir");
        }
    }
}
