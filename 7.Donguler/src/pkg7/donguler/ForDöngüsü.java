package pkg7.donguler;

public class ForDöngüsü {

    public static void main(String[] args) {

        //FOR DÖNGÜSÜ GİRİŞ
        /*
        for(int i=baslangic;kosul;arttirma){
        
        }
         */
        //1 den 10 a kadar sayıları ekrana yazdırın
        /* for(int i=1;i<=100;i++){
            System.out.println(i);
         */
        //1 den 10 a kadar olan çift sayıları yazdır
        /*   for (int i = 0; i <= 10; i++) {
            if (i%2==0) {
                System.out.println(i);
            }
            
            
        }
        
         */
        //1 den 10 a kadar olan sayıları yaz ama çiftlerde sefa yazsın
        for (int i = 0; i <= 10; i++) {
            if (i%2==0) {
                System.out.println("Sefa");
            }
            else
                System.out.println(i);
        }
        
    }

}
