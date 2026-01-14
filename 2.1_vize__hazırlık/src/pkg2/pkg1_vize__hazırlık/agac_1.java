package pkg2.pkg1_vize__hazırlık;

class dugum{
    int icerik;
    dugum sol,sag;

    public dugum(int icerik) {
        this.icerik = icerik;
        sol=null;
        sag=null;
    }
}
class agac{
    dugum kok;

    public agac() {
        kok=null;
    }
    
    void ekle(dugum yeni){
        dugum once=null;
        dugum tmp=kok;
        while (tmp!=null) {            
            once=tmp;
            if ( yeni.icerik<tmp.icerik) 
                tmp=tmp.sol;
            
            else
                tmp=tmp.sag;
            
        }
        if (once==null) kok=yeni;
        
        else if(yeni.icerik<once.icerik)
           once.sol=yeni;
        else
            once.sag=yeni;
        
        
    }
    
    
}

public class agac_1 {
    
    
    public static void main(String[] args) {
        agac a=new agac();
        a.ekle(new dugum(8));
        a.ekle(new dugum(7));
        a.ekle(new dugum(10));
        System.out.println(a.kok.sol.icerik);
        System.out.println(a.kok.icerik);
        System.out.println(a.kok.sag.icerik);
    }
}
