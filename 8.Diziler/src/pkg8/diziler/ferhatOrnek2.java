package pkg8.diziler;

import java.util.ArrayList;

public class ferhatOrnek2 {
    public static void main(String[] args) {
        ArrayList<String> kursOgrenciListesi =new ArrayList<>();
        ArrayList<String> ingDersOgrenci=new ArrayList<>();
        ArrayList<String> ispanyolcaDersOgrenci=new ArrayList<>();
        
        ingDersOgrenci.add("Ferhat");
        ingDersOgrenci.add("Ahmet");
        ingDersOgrenci.add("Betül");
        ispanyolcaDersOgrenci.add("Burak");
        ispanyolcaDersOgrenci.add("Ömer");
        ispanyolcaDersOgrenci.add("Cengiz");
        
        kursOgrenciListesi.addAll(ingDersOgrenci);
        kursOgrenciListesi.addAll(ispanyolcaDersOgrenci);
        
        
        System.out.println("Kurstaki ogrenci listesi");
        for(String ogr:kursOgrenciListesi){
            System.out.println(ogr);
        }
        System.out.println("");
        System.out.println("İNG alan ogrenci listesi");
    }
    
}
