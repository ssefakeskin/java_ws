package pkg8.diziler;

import java.util.Scanner;

public class dizideTekrarEdenSayilariBulan {
    public static void main(String[] args) {
      Scanner scanner=new Scanner(System.in);
        System.out.println("Dizi Boyutunu Giriniz: ");
        int size=scanner.nextInt();
        int[]numbers=new int[size];
        System.out.println("Diziin elemanlarını giriniz");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println((i+1)+". elamanı gir:");
            numbers[i]=scanner.nextInt();
            
        }
        //1,5,1,3,4,7,9,1,9,9
        //0,0,0,0,0,0,0,0,0,0 --> checked //sorgulandıysa 1 yap
        boolean[] checked=new boolean[numbers.length];
        System.out.println("Dizideki tekrar eden sayılar");
        for (int i = 0; i < numbers.length; i++) {
            int count=1;
            if (!checked[i]) {
             for (int j = i+1; j < numbers.length; j++) {
                 if (numbers[i]==numbers[j]) {
                     count++;
                     checked[j]=true;
                          
                 }
            } 
                if (count>1) {
                    System.out.println(numbers[i]+" ("+count+"kez)");
                    
                }
            }
            
            
        }
        
    }
    
}
