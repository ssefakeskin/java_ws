package AhmetCinar1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Classlar2 {
   public static Scanner klavye=null;//nesneyi global tanımlama
    public Classlar2(Scanner x){//constructor parametre olarak nesne geldi
        oku(x);
    }
    private void oku(Scanner x1){
        int t=x1.nextInt();
        System.out.println("Girilen sayı= "+t+" dir");
    }
    public static void main(String[] args) throws FileNotFoundException {
        klavye=new Scanner(System.in);
        File fx=new File("ali.txt");
        klavye=new Scanner(fx);
        Classlar2 bb=new Classlar2(klavye);
    }
    // bb. ile ulaşılamaz
}
