package dersornekleri;

public class DersOrnekleri12 {
    public static void main(String[] args) {
        int toplam=0;
        for (int n = 0; n <= 3; n++) {
            int carpim=1;
            for (int m = 0; m <= 4; m++) {
                carpim*=(m+n);
            }
            toplam+=carpim;
                     
        }
int carpim2=1,toplam2=0;
        for (int n = 0; n <= 3; n++) {
            toplam2=0;
            for (int m = 0; m < 10; m++) {
                toplam2+=(m*n);
            }
                    carpim2*=toplam2;
        }
        System.out.println(toplam+carpim2);
    }
    
}
