package pkg8.diziler;

import java.util.Scanner;

public class DersOrnek2 {
    public static void main(String[] args) {
        //kullanıcıdan alınan tamsayı dizisini sıralayıp,ilkgirilen diziden çıkaran ve bunu ekrana yazdıran program
        Scanner k =new Scanner(System.in);
        System.out.println("Dizi uzunluğunu giriniz: ");
        int diziuzunluk=k.nextInt();
        k.nextLine();
        int[] dizi1=new int[diziuzunluk];
        int[] dizi2=new int[diziuzunluk];
        int[] dizi3=new int[diziuzunluk];
        for (int i = 0; i <diziuzunluk; i++) {
            System.out.println(i+". indexin degerini gir");
            dizi1[i]=k.nextInt();
            k.nextLine();
        }
        for (int i = 0; i <4; i++) {
                for (int j = 1; j <=3; j++) {
                    if (dizi1[i]>dizi1[j]) {
                        dizi2[i]=dizi1[i];
                    }
                    else{
                        dizi2[i]=dizi1[j];
                    }
                }
            }
        for (int i = 0; i < 4; i++) {
        dizi3[i]=dizi1[i]-dizi2[i];
            System.out.println(dizi3[i]);
            
        }
        
        }
    }
    

