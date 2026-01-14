package pkg2.pkg1_vize__hazırlık;

class Ogrenci{
    Ogrenci onceki;
    Ogrenci sonraki;
    int no;
    int not;
    String isim;

    public Ogrenci(int no,int not,String isim) {
        onceki = null;
        sonraki = null;
        this.no = no;
        this.not=not;
        this.isim=isim;
    }
    
    
}

 class IkıYonluListe {
    Ogrenci bas,son=null;
    
    void basaEkle(int no,int not,String isim){
        Ogrenci yogrenci=new Ogrenci(no,not,isim);
        if (bas==null) {
            son=yogrenci;
        }
        else{
            yogrenci.sonraki=bas;
            bas.onceki=yogrenci;
        }
        bas=yogrenci;
    }
    
    void sonaEkle(int no,int not,String isim){
     Ogrenci yogrenci=new Ogrenci(no,not,isim);
        if (bas==null) {
            bas=yogrenci;
        }
        else{
            yogrenci.onceki=son;
            son.sonraki=yogrenci;
        }
     son=yogrenci;
 }
    
    void arkasinaEkle(int sira,int no,int not,String isim){
        Ogrenci yogrenci=new Ogrenci(no,not,isim);
        int j=1;
        Ogrenci temp=bas;
        if (bas==null) {
            System.out.println("arkasina ekleme yapılamaz");
            return;
        }
        if (sira<=ogrsayisi()) {
            
       
        while (sira!=j) {            
            j++;
            temp=temp.sonraki;
        }
        if (temp==son) {
            son.sonraki=yogrenci;
            yogrenci.onceki=son;
            son=yogrenci;
        }
        else{
        yogrenci.sonraki=temp.sonraki;
        temp.sonraki=yogrenci;
        yogrenci.sonraki.onceki=yogrenci;
        yogrenci.onceki=temp;
        }
         }
        else{
            System.out.println("sira bulunmadı");
            return;
        }
        
    }
    
    void bastanSil(){
        
        if (bas==null) {
            System.out.println("eleman yok silinemez");
        }
        else if (bas==son) {
            bas=son=null;
        }
        else{
        bas=bas.sonraki;
       // bas.onceki.sonraki=null; bu satıra gerek yok çünkü istesekte bu elemana ulaşamayız
        bas.onceki=null;
        }
        
    }
    
    void sondanSil(){
        
        if (son==null) {
            System.out.println("eleman yok silinemez");
        }
        else if (bas==son) {
            bas=son=null;
        }
        else{
            son=son.onceki;
            son.sonraki=null;
        }
        
    }
    
void seciliSil(int gno){
    if (bas == null) {
        System.out.println("liste boş silinemez");
        return;
    }
    
    Ogrenci temp = bas;
    
    // ✓ Null kontrolü ile arama (çok daha hızlı!)
    while (temp != null && temp.no != gno) {
        temp = temp.sonraki;
    }
    
    // Bulunamadıysa
    if (temp == null) {
        System.out.println("Öğrenci bulunamadı");
        return;
    }
    
    // Silme işlemleri
    if (bas == son) {
        bas = son = null;
    }
    else if (temp == bas) {
        bastanSil();
    }
    else if (temp == son) {
        sondanSil();
    }
    else {
        temp.onceki.sonraki = temp.sonraki;
        temp.sonraki.onceki = temp.onceki;
        temp.onceki = null;
        temp.sonraki = null;
    }
}
    
    int ogrsayisi(){
        int sayi=0;
        Ogrenci temp=bas;
        while (temp!=son) {            
            temp=temp.sonraki;
            sayi++;
        }
        return sayi;
    }
    
}
