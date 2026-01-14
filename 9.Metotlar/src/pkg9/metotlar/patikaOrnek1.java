package pkg9.metotlar;
public class patikaOrnek1 {
    static boolean isPalindrom(int input){
        int tmp,tersSayi=0,kalan;
        tmp=input;
        while (tmp!=0) {            
         kalan=tmp%10;
         tersSayi=tersSayi*10+kalan;
         tmp/=10;
        }
        if (input==tersSayi) {
           return true; 
        }
        else
            return false;
        
    }
    public static void main(String[] args) {
      //palindrom sayılar  121
        System.out.println(isPalindrom(1213));
    }
    
}
