package com.enesbayram;

public class Ogrenci {
    public int id; //değişken-field-property
    public String isim;
    public String soyisim;
    private String cinsiyet;//dış dünyaya kapalı.
    
    //method overloading
    //parametre sayısı farklı olacak
    //yada parametre tipleri farklı olmalı
    public Ogrenci(){//geri dönüş tipi olmaz

        
    }
    public Ogrenci(String cinsiyet){
        
        this.cinsiyet=cinsiyet;//yukarıda tanımlamış olduğun cinsiyetin içine parametre olarak geleni yaz
    }
    public void cinsiyetYadir(){
        System.out.println("Cinsiyet:"+this.cinsiyet);
    }

    public Ogrenci(int id,String isim,String soyisim) {//constructorların geri dönüş tipi olmaz
       // System.out.println("Ogrenci sınıfının yapıcı metodu çalıştı");
       //this:şuan üzerinde çalıştığın class
       this.id=id;
       this.isim=isim;
       this.soyisim=soyisim;
    }
    
    
}
