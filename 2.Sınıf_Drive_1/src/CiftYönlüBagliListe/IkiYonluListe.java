package CiftYönlüBagliListe;

class Link{
    public int veri;
    public Link sonraki;
    public Link önceki;

    public Link(int d) {
        veri=d;
    }
    public void listele(){
        System.out.print(veri+" ");
    }
}

class IkiYonluListe{
    Link ilk;
    Link son;

    public IkiYonluListe() {
        ilk=null;
    son=null;
    }
    public boolean bosMu(){
        return ilk==null;
    }
    public void basaEkle(int yeni){
        Link yeniDugum =new Link(yeni);
        if (bosMu())son=yeniDugum; 
            else
            ilk.önceki=yeniDugum;
        yeniDugum.sonraki=ilk;
        ilk=yeniDugum;
        
    }
    public void sonaEkle(int yeni){
        Link yeniDugum=new Link(yeni);
        if (bosMu()) {
            ilk=yeniDugum;
        }
        else{
            son.sonraki=yeniDugum;
            yeniDugum.önceki=son;
        }
        son=yeniDugum;
    }
    public boolean arkasinaEkle(int anahtar,int yeni){
        Link temp=ilk;
        while(temp.veri!=anahtar){
            temp=temp.sonraki;
            if (temp==null) {
                return false;
            }
        }
        Link yeniDugum =new Link(yeni);
        if (temp==son) {
            yeniDugum.sonraki=null;
             son=yeniDugum;
        }
        else{
            yeniDugum.sonraki=temp.sonraki;
        }
        yeniDugum.önceki=temp;
        temp.sonraki=yeniDugum;
        return true;
    }
    
    public boolean Ara(int anahtar){
        Link temp=ilk;
        while (temp.veri!=anahtar) {            
            temp=temp.sonraki;
            if (temp==null) {
                return false;
            }
        }
        return true;
        
    }
    
    public Link bastanSil(){
        Link gecici=ilk;
        if (ilk.sonraki==null) {
            son=null;
        }
        else{
            ilk.sonraki.önceki=null;
            ilk=ilk.sonraki;
            
        }
        return gecici;
    }
    
    public Link sondanSil(){
        Link gecici=son;
        if (ilk.sonraki==null) {
            ilk=null;
        }
        else
            ilk.sonraki=null;
        ilk=ilk.sonraki;
        return gecici;
    }
    
    public Link seciliSil(int anahtar){
        Link temp=ilk;
        while (temp.veri!=anahtar) {            
            temp=temp.sonraki;
            if (temp==null) 
                return null;
        }
        if (temp==ilk) 
            ilk=temp.sonraki;
            
            else
                temp.önceki.sonraki=temp.sonraki;
                
            if(temp==son)
            son=temp.önceki;
            
            else
                temp.sonraki.önceki=temp.önceki;
            
            return temp;
        }
    void enYuksek(){
        Link temp=ilk;
        Link max=null;
        while (temp.sonraki!=null) {            
            if(temp.veri>temp.sonraki.veri){
                max=temp;}
            temp=temp.sonraki;
        }
        System.out.println(max.veri);
    }
    public void yazdir(){
        System.out.print("Liste: ");
        Link temp=ilk;
        while(temp!=null){
            temp.listele();
            temp=temp.sonraki;
        }
        System.out.println("");
    }
    
    public static void main(String[] args) {
        IkiYonluListe liste=new IkiYonluListe();
        liste.basaEkle(4);
        liste.basaEkle(3);
        liste.sonaEkle(6);
        liste.sonaEkle(7);
        liste.arkasinaEkle(4, 5);
        liste.yazdir();
        
        if (liste.bosMu()) {
            System.out.println("liste boş");
        }
        else{
            System.out.println("liste dolu");
        }
        
        liste.bastanSil();
                liste.yazdir();
                liste.sondanSil();
                liste.yazdir();
                liste.seciliSil(4);
                liste.yazdir();
                
    }
    
    
    
    
}

        
        
        
