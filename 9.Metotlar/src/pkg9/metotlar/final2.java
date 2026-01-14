package pkg9.metotlar;
public class final2 {
    public static void main(String[] args) {
        //10 elemanlı tamsayı dizisindeki en büyük tek sayıyı bulan program
        int[]dizi={12,13,26,51,72,31,81,93,100,42};
        int max=0;
        for (int i = 0; i < dizi.length; i++) {
            if (dizi[i]%2!=0 && dizi[i]>max) {
                max=dizi[i];
            }
        }
        System.out.println("En buyuk elaman: "+max);
    }
    
}
