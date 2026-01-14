package pkg9.metotlar;

public class final3 {
    public static void main(String[] args) {
      int[]dizi={1,4,-99,10,-62,6,-7,8,-104};  
        System.out.println(negatifToplam(dizi));
     
    }
    public static int negatifToplam(int[]dizi){
         int toplam=0;
        for (int i = 0; i < dizi.length; i++) {
            if (dizi[i]<0) {
                toplam+=dizi[i];
            }
        }
 return toplam;
    }
}
