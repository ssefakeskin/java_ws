package pkg8.diziler;

public class DersOrnek6 {
    public static void main(String[] args) {
        
    
    
    int[][] matris1={{1,3},{1,0},{1,2}};
    int[][] matris2={{0,0},{7,5},{2,1}};
    int[][] toplam=new int[3][2];
    
    for(int i =0 ;i<toplam.length;i++  ){
        for (int j = 0; j < toplam[i].length; j++) {
             toplam[i][j]=matris1[i][j]+matris2[i][j];
        }
    }
        for (int[] is : toplam) {
            for (int i : is) {
                System.out.println(i+" ");
                
            }
            System.out.println("");
        }
    
        }
}
