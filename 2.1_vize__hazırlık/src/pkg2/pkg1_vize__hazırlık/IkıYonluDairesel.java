package pkg2.pkg1_vize__hazırlık;
class Dugum{
    Dugum onceki;
    Dugum sonraki;
    int icerik;

    public Dugum(int icerik) {
        onceki = null;
        sonraki = null;
        this.icerik = icerik;
    }
    
}

public class IkıYonluDairesel {
    Dugum bas=null;
void ekle(int icerik) {
    Dugum ydugum = new Dugum(icerik);
    
    if (bas == null) {  // Liste boş
        bas = ydugum;
        ydugum.sonraki = ydugum;  // ✓ Kendine işaret eder
        ydugum.onceki = ydugum;    // ✓ Dairesel!
    }
    else {
        Dugum son = bas.onceki;  // Son düğümü bul
        
        ydugum.sonraki = bas;
        ydugum.onceki = son;
        son.sonraki = ydugum;
        bas.onceki = ydugum;
        bas = ydugum;  // Yeni baş
    }
}

void sil(int anahtar){
    Dugum temp=bas;
    if (bas==null) {
        System.out.println("Silinecek eleman yok");
    }
    else{
        while (temp.icerik!=anahtar) {            
            temp=temp.sonraki;
        }
        temp.onceki.sonraki=temp.sonraki;
        temp.sonraki.onceki=temp.onceki;
    }
}

void listele() {
    if (bas == null) {
        System.out.println("eleman yok");
        return;
    }
    
    Dugum temp = bas.sonraki;
    System.out.print(bas.icerik + " --> "); 
    
    while (temp != bas) {
        System.out.print(temp.icerik + " --> ");  // print
        temp = temp.sonraki;
    }
    
    System.out.println("(başa döndü)");  // Satır sonu
}

    
}
