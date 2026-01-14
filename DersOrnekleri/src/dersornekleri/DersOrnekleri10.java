package dersornekleri;

public class DersOrnekleri10 {
    public static void main(String[] args) {
        int m=1;
        int n=1;
        int a=1;
        int b=1;
        int c=1;
        int d=1;
        int toplam1=0;
        int toplam2=0;
        for (int i = 0; i < 4; i++) {
            m=m*a;
            a+=1;
           
            toplam1=m+n;
        }
         for (int j = 0; j <3; j++) {
                n=n+b;
                b+=1;
            }
         toplam1=m+n;
        for (int i = 0; i < 4; i++) {
            n=n*a;
            c+=1;
        }
         for (int j = 0; j <3; j++) {
                m=m+b;
                d+=1;
            }
         toplam2=m+n;
        System.out.println("toplam:"+toplam1);
         System.out.println("toplam:"+toplam2);
        
    }
    
}
