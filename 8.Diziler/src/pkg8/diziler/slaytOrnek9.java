package pkg8.diziler;
public class slaytOrnek9 {
    public static void main(String[] args) {
        int[] dizi=new int[41];
        int a=21;
        dizi[a]=3;
        int yazi=1;
        int tura=2;
        for (int i = 0; i < 20; i++) {
          int sonuc=(int)(1+Math.random()*2);
        if (sonuc==1) {
            dizi[a]=0;
            dizi[++a]=3;
            
        }
        else  {
            dizi[a]=0;
            dizi[--a]=3;
            
        }
   
        }
        for (int i = 0; i < dizi.length; i++) {
            if (dizi[i]==3) {
                System.out.println(i);
            }
        }
               
        
    }
    
}
