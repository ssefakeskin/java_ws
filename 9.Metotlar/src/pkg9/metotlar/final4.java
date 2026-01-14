package pkg9.metotlar;

public class final4 {
    public static void main(String[] args) {
     String[][]dizi={{"Sefa","Keskin"},{"Ali","Mehmet"},{"Emir","Eray"}};   
        sutunBirlestir(dizi);
    }
    
    
   public static void sutunBirlestir(String[][]dizi){
       String yenidizi[]=new String[dizi.length*dizi[0].length];
       for (int i = 0; i < dizi[i].length; i++) {
           for (int j = 0; j < dizi.length; j++) {
               yenidizi[i]+=dizi[j][i];
           }
       }
       for (int i = 0; i < dizi.length; i++) {
           System.out.print(yenidizi[i]+" ");
       }
   } 
}
