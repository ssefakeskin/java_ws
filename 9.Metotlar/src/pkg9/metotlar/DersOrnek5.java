package pkg9.metotlar;

public class DersOrnek5 {
    public static void main(String[] args) {
        int m1[][] ={{2,3},{4,5}};
        int sonuc[][]= new int [m1.length][m1[0].length];
        
        for (int i = 0; i <m1.length; i++) {
            for (int j = 0; j <m1[0].length; j++) {
                sonuc[i][j]=m1[i][j];
            }
        }
        
        
        
    }
}
