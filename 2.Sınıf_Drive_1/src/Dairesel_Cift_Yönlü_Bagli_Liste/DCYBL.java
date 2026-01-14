package Dairesel_Cift_Yönlü_Bagli_Liste;

public class DCYBL {
   Dugum bas; 
   public void ekle(String kisi){
       Dugum yeniDugum=new Dugum();
       yeniDugum.setKisi(kisi);
       if (bas==null) {
           bas=yeniDugum;
           bas.setSonraki(yeniDugum);
           bas.setOnceki(yeniDugum);
           return;
       }
       Dugum temp=bas.getOnceki();
       temp.setSonraki(yeniDugum);
       yeniDugum.setOnceki(temp);
       yeniDugum.setSonraki(bas);
       bas.setOnceki(yeniDugum);
   }
   
   public void sil(String bilgi){
       if(bas==null){System.out.println("Liste boş");return;}
       Dugum temp=bas;
       while (temp.getKisi()!=bilgi) {           
           temp=temp.sonraki;
       }
       temp.onceki.setSonraki(temp.sonraki);
       temp.sonraki.setOnceki(temp.onceki);
   }
   
   public void listele(){
       if (bas==null) {
           System.out.println("liste boş");
           return;
       }
       System.out.println(" ");
       System.out.println(bas.kisi);
       Dugum temp=bas.sonraki;
       while (temp!=bas) {           
           System.out.println(temp.kisi);
           temp=temp.sonraki;
       }
   }
    public static void main(String[] args) {
        DCYBL d=new DCYBL();
        d.ekle("Ayse");
        d.ekle("Fatma");
        d.ekle("Ali");
        d.ekle("Veli");
        d.listele();
        d.sil("Ali");
        System.out.println();
        d.listele();
    }
   
}
