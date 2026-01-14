package pkg9.metotlar;

public class DersOrnek2 {
    public static void main(String[] args) {
        int sayi=11;
        int kalan;
        System.out.println(ikiklikTaban(sayi));       
       
        }
    public static String ikiklikTaban(int sayi){
             String binary="";
        while (sayi!=0) { 
            binary+=(sayi%2);
            sayi/=2;
        }
        String yeniDizi="";
        for (int i = binary.length()-1; i >= 0; i--) {
            yeniDizi+=binary.charAt(i);
        }
         return yeniDizi;   
    }
}

