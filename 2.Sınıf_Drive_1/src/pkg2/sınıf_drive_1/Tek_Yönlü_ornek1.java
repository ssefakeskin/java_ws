package pkg2.sınıf_drive_1;


class eleman{
    int no;
    String isim;
    int sınıf;
    eleman ileri;

    public eleman(int no, String isim,int sınıf) {
        this.no = no;
        this.isim = isim;
        this.sınıf=sınıf;
        ileri=null;
    }
    
    
}


public class Tek_Yönlü_ornek1 {
    
    public static void main(String[] args) {
         eleman ogr1=new eleman(1,"sefa",2);
         eleman ogr2=new eleman(2,"ali",3);
         eleman ogr3=new eleman(3,"veli",4);
         ogr1.ileri=ogr2;
         ogr2.ileri=ogr3;
         eleman tmp=ogr1;
         while(tmp!=null){
             System.out.print(tmp.isim+" "+tmp.no +" "+tmp.sınıf+"-->");
             tmp=tmp.ileri;
         }
         
        
        
    }
}
