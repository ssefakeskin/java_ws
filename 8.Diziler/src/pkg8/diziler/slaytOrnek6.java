package pkg8.diziler;
public class slaytOrnek6 {
    public static void main(String[] args) {
      int[] dizi=new int[300];
        for (int i = 0; i < 300; i++) {
            dizi[i]=i+1;
        }
        for (int i = 0; i < 300; i++) {
            if (dizi[i]%7==0) {
                System.out.println(dizi[i]+" ");
            }
        }
        
        
        
    }
    
}
