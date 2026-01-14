package pkg9.metotlar;

public class dönemiki4 {
    
    public static int diziToplam(int[]dizi,int index){
        if (dizi==null || index<0 || index>dizi.length) {
            return 0;
        }
        
        if (index==dizi.length-1) {
            
            return dizi[index];
            
        }
        return dizi[index]+diziToplam(dizi, index+1);
        
    }
    
    
    
    
    
    
    public static void main(String[] args) {
        
        int[]dizi ={1,5,7,2,8};
       int sonuc= diziToplam(dizi, 0);
        System.out.println("Elamanların Toplami: "+sonuc);
        
        
    }
    
}
