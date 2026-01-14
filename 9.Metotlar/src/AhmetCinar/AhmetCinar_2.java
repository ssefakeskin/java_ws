package AhmetCinar;

public class AhmetCinar_2 {
    
    public static int[] buyuk_bul(int[][] a){
        int msatir=0;
        int msutun=0;
        int satir=a.length;
        int sutun=a[0].length;
        //System.out.println(satir+" "+sutun);
        int enbuyuk=a[0][0];
        for (int i = 0; i <satir; i++) 
            for (int j = 0; j < sutun; j++) 
                if(enbuyuk<=a[i][j]){ enbuyuk=a[i][j]; msatir=i ; msutun=j;}
        
        
                int deger[]={enbuyuk,msatir,msutun};
                return deger;
         
        
    }
    
    public static void main(String[] args) {
        //kendisine parametre olark gelen 2 boyutlu dizi içindeki en buyuk sayıyı
        //,yerinisatır ve sutun olarak geri döndüren method
        int a[][]={{3,4,5,7},{5,12,-7,19},{8,32,-56,0}};
        int dd[]=new int[3];
        
        dd=buyuk_bul(a);
        System.out.println(dd[0]+" "+dd[1]+" "+dd[2]);
    }
    
}
