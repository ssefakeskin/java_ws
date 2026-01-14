package pkg9.metotlar;

public class DersOrnek4 {//matrisler çarpımı
    public static void main(String[] args) {
        int [][] m1={{1,2,3},{4,5,6},{7,8,9}};
        int [][] m2 ={{1,2,3,4},{4,5,6,7},{7,8,9,10}};
        int sonuc [][]=new int[m1.length][m2[0].length];
        for (int i = 0; i < m1.length; i++) {
            for (int j = 0; j <m2[0].length; j++) {
                int toplam=0;
                 for (int k = 0; k < m1[0].length; k++) {
            toplam+=m1[i][k]*m2[k][j];
            }
            sonuc[i][j]=toplam;
        }
       
        }
        for (int i = 0; i < sonuc.length; i++) {
            for (int j = 0; j <sonuc[0].length; j++) {
                System.out.print(sonuc[i][j]+" ");
            }
            System.out.println("");
        }
    }
    
}
