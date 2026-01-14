package AhmetCinar;
//parametre olarak gelen sayı dizi içinde 5 olup olmadığı

public class AhmetCinar_4 {
    
    public static int i=0,sayac=0;//global tanımlama
    
   /* public static int bul(int a[],int i,int sayac){
        if(i>=a.length) return sayac;
        else
            if(a[i]==100)return bul(a,++i,++sayac);// sayac++;
        
        return bul(a,++i,sayac);
        
    }
    */
     public static int bul(int a[]){
        if(i>=a.length) return sayac;//kontrol ve durma kısmı
        else
            if(a[i]==100){ i=i+1;sayac++;return bul(a);}
            else{ i++; return bul(a);}
        
    }
    
    
    
    public static void main(String[] args) {
        int a[]={2,4,-8,100,8,65,89,234,100,456};
        int adet=bul(a);
        System.out.println(adet+" tane 100 vardır");
        
    }
}
