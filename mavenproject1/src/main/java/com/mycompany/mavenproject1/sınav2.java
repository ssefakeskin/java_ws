package com.mycompany.mavenproject1;
public class sınav2 {
    static int sonuc=0;
    public static void main(String[] args) {
        if (true) {
            if (true) {
                
            }
        }
        
        karekökDöndür(37);
    }
    public static void karekökDöndür(int sayi){
        for (int i = 1; i >= sayi; i++) {
            if (i*i>sayi) {
                int sonuc=i-1;
            }
            else
                continue;
        }
        System.out.println("Sonuc:"+sonuc);
        
    }
}
