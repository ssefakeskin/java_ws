package TekYonluDairesel;

public class TekYonluBagliDaireselListe {
    Dugum son;
    
    void ekle(int eleman){
         Dugum temp=new Dugum();
         temp.icerik=eleman;
         if (son==null) {
            temp.next=temp;
            son=temp;
        }
         else{
             temp.next=son.next;
              son.next=temp;
              son=temp;
         }
                
    }
    void listele(){
        Dugum temp=son.next.next;
        System.out.println(son.next.icerik);
        while (temp!=son.next) {            
            System.out.println(temp.icerik);
            temp=temp.next;
        }
    }
    
    Dugum ara(int eleman){
        Dugum temp=son.next.next;
        if (son.next.icerik==eleman) {
            return son.next;
        }
        else{
            while (temp!=son.next) {                
                if (temp.icerik==eleman) {
                    return temp;
                }
            }
        }
        return null;
    }
    
    void sil(int eleman){
        Dugum temp=son.next.next;
        Dugum bironceki=son.next;
        if (son.next.icerik==eleman) {
            son.next=son.next.next;
        }
        else{
            while (temp!=son.next) {                
                if (temp.icerik==eleman) {
                    bironceki.next=temp.next;
                    if (temp==son) {
                        son=bironceki;
                    }
                }
                bironceki=temp;
                temp=temp.next;
            }
        }
    }
    
}
