package pkg2.pkg1_vize__hazırlık;

class dugum{
    int icerik;
    dugum sonraki;

    public dugum(int icerik) {
        this.icerik = icerik;
        sonraki = null;
    }
}

class yigit {
    dugum ust;

    public yigit() {
        ust =null;
    }
    
    void push(int icerik){
        dugum ydugum=new dugum(icerik);
        if (ust==null) {
         ust=ydugum;   
        }
        else{
         ydugum.sonraki=ust;
         ust=ydugum;
        }
    }
    
    void pop(){
        if (ust==null) {
            System.out.println("eleman çıkarılamaz");
        }
        else{
            ust=ust.sonraki;
        }
    }
    
    void listele(){
        dugum temp=ust;
        while (temp!=null) {
            System.out.println(temp.icerik);
            temp=temp.sonraki;
        }
}
    
}
    
    public class YigitListeyle {
        public static void main(String[] args) {
               yigit a=new yigit();
               a.push(10);
               a.push(11);
               a.push(12);
               a.push(13);
               a.listele();
               a.pop();
               a.pop();
               System.out.println("-------------");
               a.listele();
        
        
    }
    }
    
    

