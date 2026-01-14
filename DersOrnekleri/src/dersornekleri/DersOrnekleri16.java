package dersornekleri;

public class DersOrnekleri16 {
    public static void main(String[] args) {
        String str1="aaabbc";
        String str2="caxcaf";
        String str3="asafsa";
        int sayac2=0,sayac3=0;
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i)==str2.charAt(i)) {
                sayac2++;
            if(str1.charAt(i)==str3.charAt(i))
                sayac3++;
            }
            if (sayac2>sayac3) {
                System.out.println("2.daha benzer"+sayac2+" "+sayac3);
            }
        }
        
    }
    
}
