package pkg8.diziler;

import java.util.ArrayList;

public class ferhatders1 {
    public static void main(String[] args) {
    //dinamik dizi: elaman sayısı bilinmeyen,sürekli artan
        ArrayList<String> dersListesi=new ArrayList<String>();
    /*
        add(dizi hangi türdeyse onun türünde elaman eklenir)
        remove
        get
        indexOf
        */
    dersListesi.add("Matematik");
    dersListesi.add("Fizik");
    dersListesi.add("Kimya");
        for (String ders : dersListesi) {
            System.out.println(ders);
        }
        dersListesi.remove(1);//1. indextekini siler
        for (int i = 0; i <dersListesi.size(); i++) {
            System.out.println(dersListesi.get(i)); 
        }
        
        
    
    }
    
}
