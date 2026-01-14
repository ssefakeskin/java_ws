package pkg9.metotlar;
public class patikaOrnek4 {
    public static void main(String[] args) {
        //palindromik kelimeler
        //kapak,yapay,yatay,teğet
        String str="kapak",tmp="";
        for (int i = str.length()-1; i >= 0; i--) {
            System.out.println(str.charAt(i));
            tmp+=str.charAt(i);
        }
        if (tmp.equals(str)) {
            System.out.println("Polindromik");
        }
        
        
        
    }
    
}
