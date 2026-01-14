package pkg9.metotlar;
public class final6 {
    public static void main(String[] args) {
        fonksiyon();
    }
    public static void fonksiyon(){
        int f = 0;
        for (int i = 1; i <=2; i++) {
            int carpim=1;
            for (int j = 1; j <=3; j++) {
                int toplam=0;
                for (int k = 2; k <=4; k++) {
                    toplam+=(i+j+k);
                    
                }
                carpim*=toplam;
            }
            f+=carpim;
        }
        System.out.println("islemin Sonucu: "+f);

    }
}
