package pkg8.diziler;

public class DersOrnek3 {
    public static void main(String[] args) {
        //5 takımlı futbol ligi;her biri birbiriyle 2 maç yapacak;rastgele birisi kazanacak veya berabere kalacak
        //Dizide puanları tuttuktan sonra,sıralayıp ekrana kulüp adıyla beraber puanı yazdırın
        int[] takım1=new int[8];
        int[] takım2=new int[8];
        int[] takım3=new int[8];
        int[] takım4=new int[8];
        int[] takım5=new int[8];
        for (int i = 0; i < 8; i++) {
            takım1[i]=(int)(Math.random())*4;
            takım2[i]=(int)(Math.random())*4;
            if (takım1[i]>takım2[i]) {
                takım1[i]=3;
                takım2[i]=0;
            }
            else if (takım1[1]==takım2[i]) {
                takım1[i]=1;
                takım2[i]=1;
            }
            else{
                takım1[i]=0;
                takım2[i]=3;
            }
              takım3[i]=(int)(Math.random())*4;
            takım4[i]=(int)(Math.random())*4;
            if (takım3[i]>takım4[i]) {
                takım3[i]=3;
                takım4[i]=0;
            }
            else if (takım3[1]==takım4[i]) {
                takım3[i]=1;
                takım4[i]=1;
            }
            else{
                takım3[i]=0;
                takım4[i]=3;
            }
         
        }
        
        
        
    }
    
}
