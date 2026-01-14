package pkg2.sınıf_drive_1;
class eleman{
    int icerik;
    eleman ileri;

    public eleman(int icerik) {
        this.icerik = icerik;
        this.ileri = ileri;
        ileri=null;
    }
    
}
class liste{
    eleman bas;
    eleman son;

    public liste() {
        bas=null;
        son=null;
    }
    void basaEkle(eleman e){
        if (son==null) {
         bas=e;
         son=e;
        }
        else{
            e.ileri=bas;
            bas=e;
        }
    }
    void sonaEkle(eleman e){
        if (bas==null) {
            bas=e;
            son=e;
        }
        else{
            son.ileri=e;
            son=e;
        }
    }
    
    eleman ara(int deger){
        eleman tmp=bas;
        while (tmp!=null) {           
            if (tmp.icerik==deger) 
                return tmp;
                tmp=tmp.ileri;
        }
        return null;
    }
    
    void listebasisil(){
        bas=bas.ileri;
        if (bas==null) {
         son=null;   
        }
    }
}

public class Tek_Yönlü_Sınıf_Drive_2 {
    public static void main(String[] args) {
        liste l1=new liste();
        l1.basaEkle(new eleman(5));
        l1.basaEkle(new eleman(12));
        l1.basaEkle(new eleman(14));
        l1.basaEkle(new eleman(8));
        l1.sonaEkle(new eleman(44));
        eleman tmp =l1.bas;
        while (tmp!=null) {            
            System.out.print(tmp.icerik+"-->");
            tmp=tmp.ileri;
        }
        eleman aranan=l1.ara(14);
        if (aranan==null) {
            System.out.println("bulunamadı");
        }
        else
            System.out.println("aranan eleman bulundu"+aranan.icerik);
        
        l1.listebasisil();
        
        
        while (tmp!=null) {            
            System.out.print(tmp.icerik+"-->");
            tmp=tmp.ileri;
        }
    }
    
}
